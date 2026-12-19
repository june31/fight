package pro.juin.aggro;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import pro.juin.aggro.compressor.Compressor;

public class Aggro extends AggroCommon {

	static boolean COMPRESS = true; // Set to false if compression fails

	private static final String LAST_UNIT_FILENAME = "AggroClass.txt";

	private static final String USAGE = """
			Usage: Aggro <selected file>
			The selected file is a main class (name with a '_' sign, such as CGS_Foo.java), or its input
			file (CGS_Foo.txt). Any other file means "the last aggregated main class".
			The working directory shall be the Aggro project (it contains aggro.properties).
			See README.md for the Eclipse configuration (F12 key).
			""";

	/**
	 * Result of an aggregation.
	 *
	 * @param contents the target source code
	 * @param platform the detected platform
	 * @param className the target class name, such as "Solution"
	 * @param packageName the target package name, or null for the default package
	 */
	public record Result(String contents, Platform platform, String className, String packageName) {
		public String qualifiedClassName() {
			return packageName == null ? className : packageName + '.' + className;
		}
	}

	public static void main(String[] args) {
		try {
			if (args.length != 1) fail(USAGE);
			AggroProperties.init();
			Path mainFile = resolveMainFile(args[0]);
			Result result = generate(mainFile);
			System.out.println(mainFile.getFileName() + ": " + result.platform().getName() + " platform detected");
			System.out.println("Target source successfully generated" + (COMPRESS ? " and compressed" : "")
					+ " (" + (int) Math.ceil(result.contents().length() / 1024d) + " KB)");

			if (result.platform().clipboardMode()) {
				String method = SystemClipboard.copy(result.contents());
				if (method != null) System.out.println("Target source copied to clipboard (" + method + ").");
			}

			Path output = AggroProperties.getOutputDir().toPath().resolve(result.className() + ".java");
			try {
				Files.writeString(output, result.contents());
				System.out.println("Target source saved to " + output.toAbsolutePath().normalize() + ".");
			} catch (IOException ex) {
				fail("Target source could not be saved to " + output + ".", ex);
			}
		} catch (AggroException ex) {
			System.err.println(ex.getMessage());
			System.exit(-1);
		}
	}

	/**
	 * Aggregate a main class with its sibling classes and the tools it depends on.
	 * This method has no side effect (no clipboard, no file written).
	 *
	 * @param mainFile the main class source file
	 * @return the aggregation result
	 * @throws AggroException if the aggregation fails
	 */
	public static Result generate(Path mainFile) {
		AggroProperties.init();
		String fileName = mainFile.getFileName().toString();
		if (!fileName.endsWith(".java")) fail(mainFile + " is not a Java file.");
		String mainClassName = fileName.substring(0, fileName.length() - ".java".length());
		Platform platform = Platform.detect(mainClassName);
		Unit.Context context = new Unit.Context(mainClassName, platform);

		// Main sources: the main class, then the classes of its directory (except those with a '_' sign).
		List<Unit> sources = new ArrayList<>();
		sources.add(new Unit(mainFile, Unit.Kind.MAIN, context));
		for (Path path : javaFiles(mainFile.getParent())) {
			if (path.equals(mainFile) || path.getFileName().toString().contains("_")) continue;
			sources.add(new Unit(path, Unit.Kind.SIBLING, context));
		}

		// Tools are indexed by qualified name, and parsed only when needed.
		Map<String, Path> toolPaths = new HashMap<>();
		for (File dir : AggroProperties.getToolDirectories()) {
			Path root = dir.toPath();
			for (Path path : javaFiles(root)) {
				String relative = root.relativize(path).toString().replace(File.separatorChar, '/');
				toolPaths.putIfAbsent(relative.substring(0, relative.length() - ".java".length()).replace('/', '.'), path);
			}
		}

		Set<String> javaImports = new TreeSet<>();
		Map<String, Unit> definitions = new HashMap<>(); // simple class name -> unit
		Set<String> mainNames = new HashSet<>(); // qualified names of main sources
		Deque<String> todo = new ArrayDeque<>();

		StringBuilder code = new StringBuilder();
		for (Unit unit : sources) {
			register(unit, definitions);
			for (String name : unit.classNames) mainNames.add(qualified(unit.pack, name));
			mainNames.add(qualified(unit.pack, unit.fileClassName));
			if (!code.isEmpty() && !unit.body.isEmpty()) code.append('\n');
			code.append(unit.body);
			javaImports.addAll(unit.javaImports);
			todo.addAll(unit.projectImports);
		}

		// Dependencies, recursively: imports, and same-package references (no import needed in Java).
		StringBuilder dep = new StringBuilder();
		Set<String> loaded = new HashSet<>();
		while (!todo.isEmpty()) {
			String name = todo.poll();
			if (mainNames.contains(name) || loaded.contains(name)) continue;
			Path path = toolPaths.get(name);
			if (path == null) fail("Class " + name + " is not in project scope.");
			Unit unit = new Unit(path, Unit.Kind.TOOL, context);
			String expectedPack = name.contains(".") ? name.substring(0, name.lastIndexOf('.')) : "";
			if (!unit.pack.equals(expectedPack)) fail(path, "Package shall be " + expectedPack + ".");
			loaded.add(name);
			register(unit, definitions);
			dep.append('\n').append(unit.body);
			javaImports.addAll(unit.javaImports);
			todo.addAll(unit.projectImports);
			for (String referenced : unit.referencedNames) {
				String samePackage = qualified(unit.pack, referenced);
				if (toolPaths.containsKey(samePackage)) todo.add(samePackage);
			}
		}

		// Optional or forced package declaration
		String pack = sources.get(0).packageDirective != null ? sources.get(0).packageDirective : platform.getTargetPackageName();
		StringBuilder header = new StringBuilder("// Auto-aggregated code. See https://github.com/june31/fight for details - " + new Date() + "\n\n");
		if (pack != null) header.append("package " + pack + ";\n\n");
		for (String imp : javaImports) header.append("import " + imp + ";\n"); // java/javax/gson only

		String contents = header + (COMPRESS ? Compressor.compress(code.toString(), dep.toString()) : code.toString() + dep);
		return new Result(contents, platform, context.targetClassName, pack);
	}

	private static void register(Unit unit, Map<String, Unit> definitions) {
		for (String name : unit.classNames) {
			Unit previous = definitions.putIfAbsent(name, unit);
			if (previous != null) fail(name + " is defined twice: in " + previous + " and in " + unit + ".");
		}
	}

	private static String qualified(String pack, String name) {
		return pack.isEmpty() ? name : pack + '.' + name;
	}

	/**
	 * Retrieve the main class file from the selected file. When the selected file is not a main
	 * class (or its input file), the last aggregated main class is used.
	 */
	private static Path resolveMainFile(String arg) {
		Path selected = Path.of(arg.replace('\\', '/')).toAbsolutePath().normalize();
		String name = selected.getFileName().toString();
		int dot = name.indexOf('.');
		String base = dot == -1 ? name : name.substring(0, dot);
		Path javaFile = selected.resolveSibling(base + ".java");
		Path lastPath = AggroProperties.getOutputDir().toPath().resolve(LAST_UNIT_FILENAME);

		if (base.contains("_") && Files.isRegularFile(javaFile)) {
			try {
				Files.writeString(lastPath, javaFile.toString());
			} catch (IOException ex) {
				System.err.println("Warning: Could not save class name in " + lastPath + " for future use: " + ex.getMessage());
			}
			return javaFile;
		}

		try {
			Path last = Path.of(Files.readString(lastPath).strip());
			if (!Files.isRegularFile(last)) fail("Last main class " + last + " does not exist anymore. Please select a main class and run Aggro again.");
			return last;
		} catch (IOException ex) {
			fail(selected + " is not a main class, and the last main class cannot be read from " + lastPath + ". Please select a main class and run Aggro again.");
			return null;
		}
	}

	private static List<Path> javaFiles(Path dir) {
		try (Stream<Path> stream = Files.walk(dir)) {
			return stream.filter(p -> p.toString().endsWith(".java") && Files.isRegularFile(p))
					.sorted()
					.collect(Collectors.toList());
		} catch (IOException | RuntimeException ex) {
			fail("Could not read " + dir + ".", ex);
			return null;
		}
	}
}
