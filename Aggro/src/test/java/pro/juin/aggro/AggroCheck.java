package pro.juin.aggro;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;

/**
 * Non-regression check of Aggro and Tools, on the examples of the Tools_Test project.
 *
 * <p>For each example whose name matches a plugin (CGS_Foo, ISO_Bar...):
 * <ol>
 * <li>the example is aggregated, and the result shall compile;</li>
 * <li>if an input file (Foo.txt) exists, the original program and the aggregated one are run:
 * their outputs shall be identical;</li>
 * <li>the output shall also match the expected output file (Foo.out). If this file does not
 * exist, it is created from the output of the original program: check it, then commit it.</li>
 * </ol>
 *
 * <p>Run from the Aggro directory (where aggro.properties is), with a JDK (not a JRE):
 * {@code ./aggro.sh --check [filter]}, or run this class from Eclipse. The optional filter only
 * keeps examples whose path contains it.
 */
public class AggroCheck {

	private static final Path PROJECT = Path.of("../Tools_Test");
	private static final Path SOURCES = PROJECT.resolve("src");
	private static final long TIMEOUT_SECONDS = 60;

	private static final String JAVA = Path.of(System.getProperty("java.home"), "bin", "java").toString();

	private final JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
	private final Path work;
	private final String libraries;
	private int ok, ko, created;

	private AggroCheck() throws IOException {
		if (compiler == null) throw new IllegalStateException("A JDK is required (no Java compiler found in " + System.getProperty("java.home") + ").");
		work = Files.createTempDirectory("aggrocheck");
		try (Stream<Path> libs = Files.list(PROJECT.resolve("lib"))) {
			libraries = libs.filter(p -> p.toString().endsWith(".jar"))
					.map(p -> p.toAbsolutePath().toString())
					.collect(Collectors.joining(File.pathSeparator));
		}
	}

	public static void main(String[] args) throws Exception {
		String filter = args.length > 0 ? args[0] : "";
		AggroProperties.init();
		AggroCheck check = new AggroCheck();
		boolean success = check.run(filter);
		System.exit(success ? 0 : 1);
	}

	private boolean run(String filter) throws Exception {
		// Compile the original programs: tools + all Tools_Test sources.
		Path original = work.resolve("original");
		List<Path> sources = new ArrayList<>();
		for (File dir : AggroProperties.getToolDirectories()) sources.addAll(javaFiles(dir.toPath()));
		sources.addAll(javaFiles(SOURCES));
		String errors = compile(sources, original);
		if (errors != null) {
			System.out.println("Tools or Tools_Test do not compile:\n" + errors);
			return false;
		}

		List<Path> examples = javaFiles(SOURCES).stream()
				.filter(p -> p.toString().replace('\\', '/').contains(filter))
				.filter(p -> {
					String name = className(p);
					return name.contains("_") && Platform.isSupported(name);
				})
				.collect(Collectors.toList());
		System.out.println("Checking " + examples.size() + " examples of " + SOURCES.toAbsolutePath().normalize() + "\n");

		int index = 0;
		for (Path example : examples) check(example, original, work.resolve("case" + index++));

		System.out.println("\n" + ok + " OK, " + ko + " KO" + (created > 0 ? ", " + created + " expected output file(s) created: check them, then commit them" : "") + ".");
		if (ko == 0) deleteRecursively(work);
		else System.out.println("Aggregated sources are kept in " + work + ".");
		return ko == 0;
	}

	private void check(Path example, Path original, Path caseDir) throws Exception {
		String label = SOURCES.relativize(example).toString().replace('\\', '/');

		// 1. Aggregation
		Aggro.Result result;
		try {
			result = Aggro.generate(example.toAbsolutePath().normalize());
		} catch (AggroException ex) {
			report(false, label, "aggregation failed: " + ex.getMessage());
			return;
		}

		// 2. Compilation of the aggregated source
		Path source = caseDir.resolve("src").resolve(result.className() + ".java");
		Files.createDirectories(source.getParent());
		Files.writeString(source, result.contents());
		Path classes = caseDir.resolve("classes");
		String errors = compile(List.of(source), classes);
		if (errors != null) {
			report(false, label, "aggregated source does not compile (" + source + "):\n" + errors);
			return;
		}

		Path input = sibling(example, ".txt");
		if (!Files.exists(input)) {
			report(true, label, "compiled (no input file, not run)");
			return;
		}

		// 3. Execution of the original and the aggregated programs
		String fullName = label.substring(0, label.length() - ".java".length()).replace('/', '.');
		Execution expected = execute(caseDir.resolve("original"), PROJECT, null,
				original.toAbsolutePath() + File.pathSeparator + libraries, fullName);
		if (expected.exitCode != 0) {
			report(false, label, "original program failed (exit code " + expected.exitCode + "):\n" + expected.errors);
			return;
		}
		Execution actual = execute(caseDir.resolve("aggregated"), caseDir, input.toAbsolutePath(),
				classes.toAbsolutePath() + File.pathSeparator + libraries, result.qualifiedClassName());
		if (actual.exitCode != 0) {
			report(false, label, "aggregated program failed (exit code " + actual.exitCode + "):\n" + actual.errors);
			return;
		}
		if (!actual.output.equals(expected.output)) {
			report(false, label, "aggregated output differs from original output: " + firstDifference(expected.output, actual.output));
			return;
		}

		// 4. Comparison with the expected output file
		Path reference = sibling(example, ".out");
		if (!Files.exists(reference)) {
			Files.writeString(reference, expected.output);
			created++;
			report(true, label, "run, " + lines(expected.output) + " line(s), expected output file created: " + reference.getFileName());
			return;
		}
		String referenceOutput = normalize(Files.readString(reference));
		if (!expected.output.equals(referenceOutput)) {
			report(false, label, "output differs from " + reference.getFileName() + ": " + firstDifference(referenceOutput, expected.output));
			return;
		}
		report(true, label, "run, " + lines(expected.output) + " line(s), identical to " + reference.getFileName());
	}

	private record Execution(int exitCode, String output, String errors) {}

	private Execution execute(Path prefix, Path directory, Path input, String classPath, String mainClass) throws Exception {
		Path out = Path.of(prefix + ".stdout");
		Path err = Path.of(prefix + ".stderr");
		ProcessBuilder builder = new ProcessBuilder(JAVA, "-cp", classPath, mainClass)
				.directory(directory.toFile())
				.redirectOutput(out.toFile())
				.redirectError(err.toFile());
		if (input != null) builder.redirectInput(input.toFile());
		Process process = builder.start();
		if (input == null) process.getOutputStream().close();
		if (!process.waitFor(TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
			process.destroyForcibly().waitFor();
			return new Execution(-1, "", "Timeout (" + TIMEOUT_SECONDS + " s)");
		}
		String errors = Files.readString(err, StandardCharsets.UTF_8).lines().limit(10).collect(Collectors.joining("\n"));
		return new Execution(process.exitValue(), normalize(Files.readString(out, StandardCharsets.UTF_8)), errors);
	}

	/** @return null if the compilation succeeds, the error messages otherwise */
	private String compile(List<Path> sources, Path destination) throws IOException {
		Files.createDirectories(destination);
		List<String> args = new ArrayList<>(List.of("-d", destination.toString(), "-encoding", "UTF-8",
				"-nowarn", "-Xlint:none", "-proc:none", "-cp", libraries));
		for (Path source : sources) args.add(source.toString());
		ByteArrayOutputStream messages = new ByteArrayOutputStream();
		int status = compiler.run(null, messages, messages, args.toArray(String[]::new));
		if (status == 0) return null;
		return messages.toString(StandardCharsets.UTF_8).lines().filter(l -> l.contains("error")).limit(5).collect(Collectors.joining("\n"));
	}

	private void report(boolean success, String label, String message) {
		if (success) ok++;
		else ko++;
		System.out.println((success ? "OK  " : "KO  ") + label + ": " + message);
	}

	private static String firstDifference(String expected, String actual) {
		String[] e = expected.split("\n", -1);
		String[] a = actual.split("\n", -1);
		for (int i = 0; i < Math.max(e.length, a.length); i++) {
			String le = i < e.length ? e[i] : "<end>";
			String la = i < a.length ? a[i] : "<end>";
			if (!le.equals(la)) return "line " + (i + 1) + ": expected [" + le + "], got [" + la + "]";
		}
		return "?";
	}

	private static int lines(String s) {
		return s.isEmpty() ? 0 : (int) s.lines().count();
	}

	private static String normalize(String s) {
		return s.replace("\r\n", "\n");
	}

	private static String className(Path path) {
		String name = path.getFileName().toString();
		return name.substring(0, name.length() - ".java".length());
	}

	private static Path sibling(Path javaFile, String extension) {
		return javaFile.resolveSibling(className(javaFile) + extension);
	}

	private static List<Path> javaFiles(Path dir) throws IOException {
		try (Stream<Path> stream = Files.walk(dir)) {
			return stream.filter(p -> p.toString().endsWith(".java")).sorted().collect(Collectors.toList());
		}
	}

	private static void deleteRecursively(Path dir) throws IOException {
		try (Stream<Path> stream = Files.walk(dir)) {
			for (Path p : stream.sorted(Comparator.reverseOrder()).collect(Collectors.toList())) Files.delete(p);
		}
	}
}
