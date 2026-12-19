package pro.juin.aggro;

import java.io.IOException;
import java.nio.charset.CharacterCodingException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import com.github.javaparser.Range;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.ImportDeclaration;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.body.TypeDeclaration;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.expr.AnnotationExpr;
import com.github.javaparser.ast.expr.NameExpr;
import com.github.javaparser.ast.expr.SimpleName;
import com.github.javaparser.ast.type.ClassOrInterfaceType;

/**
 * A Java source file, analyzed with JavaParser and transformed for aggregation.
 */
class Unit extends AggroCommon {

	enum Kind {
		/** The file containing the main class. */
		MAIN,
		/** Another file of the main class directory (without '_' in its name). */
		SIBLING,
		/** A tool file. */
		TOOL
	}

	/** Shared data of one aggregation. */
	static final class Context {
		final String mainClassName;
		final Platform platform;
		String targetClassName;

		Context(String mainClassName, Platform platform) {
			this.mainClassName = mainClassName;
			this.platform = platform;
		}
	}

	private record Edit(int begin, int end, String text) {}

	final Path path;
	final Kind kind;
	/** Package name ("" for the default package). */
	String pack = "";
	/** Name of the file, without ".java". */
	final String fileClassName;
	/** Top-level type names, after renaming of the main class. */
	final List<String> classNames = new ArrayList<>();
	/** Code from the first type declaration to the end of the file, transformed. */
	String body = "";
	/** Imports of java.*, javax.* and gson packages, in the "pack.*" form. */
	final Set<String> javaImports = new TreeSet<>();
	/** Imports of project classes (fully qualified names). */
	final Set<String> projectImports = new LinkedHashSet<>();
	/** Simple names that may refer to a type, used to find same-package dependencies. */
	final Set<String> referencedNames = new HashSet<>();
	/** Value of a "//@package xxx" header directive, if any. */
	String packageDirective;

	private String src;
	private int[] lineStarts;
	private final List<Edit> edits = new ArrayList<>();

	Unit(Path path, Kind kind, Context context) {
		this.path = path;
		this.kind = kind;
		String fileName = path.getFileName().toString();
		this.fileClassName = fileName.substring(0, fileName.length() - ".java".length());
		try {
			src = Files.readString(path, AggroProperties.getEncoding());
		} catch (CharacterCodingException ex) {
			fail(path, "File is not encoded in " + AggroProperties.getEncoding() + " (see 'encoding' in aggro.properties).");
		} catch (IOException ex) {
			fail("Could not read " + path + ".", ex);
		}
		if (src.startsWith("\uFEFF")) src = src.substring(1);
		src = src.replace("\r\n", "\n").replace('\r', '\n');
		computeLineStarts();
		CompilationUnit cu = parse(src, path.toString());
		analyze(cu, context);
	}

	private void analyze(CompilationUnit cu, Context context) {
		cu.getPackageDeclaration().ifPresent(p -> pack = p.getNameAsString());
		for (ImportDeclaration imp : cu.getImports()) manageImport(imp);

		List<TypeDeclaration<?>> types = cu.getTypes();
		if (types.isEmpty()) return; // E.g. package-info.java: nothing to aggregate.
		int bodyStart = lineStarts[begin(types.get(0)).line - 1];

		// Header directives (before the first type declaration).
		String classDirective = null;
		for (String line : src.substring(0, bodyStart).split("\n")) {
			if (line.startsWith("//@package ")) packageDirective = line.substring(11).strip();
			if (line.startsWith("//@class ")) classDirective = line.substring(9).strip();
		}

		if (kind == Kind.MAIN) {
			if (types.stream().noneMatch(t -> t.getNameAsString().equals(context.mainClassName))) {
				fail(path, "Main class " + context.mainClassName + " not found.");
			}
			context.targetClassName = classDirective != null ? classDirective : context.platform.getTargetClassName();
		}

		// Only one public type is allowed in the target file: the main class (if the platform wants it public).
		for (TypeDeclaration<?> type : types) {
			String name = type.getNameAsString();
			boolean isMainType = kind == Kind.MAIN && name.equals(context.mainClassName);
			classNames.add(isMainType ? context.targetClassName : name);
			if (!isMainType || !context.platform.isPublic()) removePublicModifier(type);
		}

		// The main class may be referenced by its name (e.g. CGS_Foo::bar) in main sources.
		if (kind != Kind.TOOL) {
			for (SimpleName name : cu.findAll(SimpleName.class)) {
				if (name.getIdentifier().equals(context.mainClassName)) {
					replace(name, context.mainClassName, context.targetClassName);
				}
			}
		}

		// Input replacement in the scanner class (e.g. Scan.INPUT = System.in).
		if (context.platform.scanReplaceMode() && classNames.contains(AggroProperties.getScannerClassName())) {
			replaceScannerInput(cu);
		}

		collectReferencedNames(cu, bodyStart);
		body = applyEdits(bodyStart);
	}

	private void manageImport(ImportDeclaration imp) {
		if (imp.isStatic()) fail(path, "Static imports are not supported: " + imp.getNameAsString());
		String text = imp.getNameAsString();
		String replacement = AggroProperties.getReplacements().get(text);
		if (replacement != null) text = replacement;
		if (imp.isAsterisk()) text += ".*";
		if (text.indexOf('_') != -1) fail(path, "Classes with _ sign shall not be imported: " + text);
		int dotPos = text.lastIndexOf('.');
		if (dotPos != -1) {
			String importPack = text.substring(0, dotPos);
			if (importPack.startsWith("java.") || importPack.startsWith("javax.") || importPack.startsWith("com.google.gson")) {
				javaImports.add(importPack + ".*");
				return;
			}
		}
		if (text.endsWith("*")) fail(path, "Project related 'star imports' are not supported: " + text);
		projectImports.add(text);
	}

	private void removePublicModifier(TypeDeclaration<?> type) {
		for (Modifier modifier : type.getModifiers()) {
			if (modifier.getKeyword() == Modifier.Keyword.PUBLIC) {
				int begin = offset(begin(modifier));
				int end = begin + "public".length();
				while (end < src.length() && (src.charAt(end) == ' ' || src.charAt(end) == '\t')) end++;
				check(begin, begin + "public".length(), "public");
				edits.add(new Edit(begin, end, ""));
			}
		}
	}

	private void replace(Node node, String expected, String text) {
		int begin = offset(begin(node));
		int end = offset(end(node)) + 1;
		check(begin, end, expected);
		edits.add(new Edit(begin, end, text));
	}

	private void replaceScannerInput(CompilationUnit cu) {
		String constant = AggroProperties.getScannerConstantName();
		VariableDeclarator declarator = cu.findAll(FieldDeclaration.class).stream()
				.filter(FieldDeclaration::isStatic)
				.flatMap(f -> f.getVariables().stream())
				.filter(v -> v.getNameAsString().equals(constant) && v.getInitializer().isPresent())
				.findFirst()
				.orElse(null);
		if (declarator == null) {
			fail(path, "Could not find the static constant " + constant + " (with an initial value) in the scanner class.");
		}
		Node init = declarator.getInitializer().get();
		edits.add(new Edit(offset(begin(init)), offset(end(init)) + 1, AggroProperties.getScannerConstantValue()));
	}

	private void collectReferencedNames(CompilationUnit cu, int bodyStart) {
		for (Node node : cu.findAll(Node.class, n -> n instanceof ClassOrInterfaceType || n instanceof NameExpr || n instanceof AnnotationExpr)) {
			int pos = offset(begin(node));
			if (pos < bodyStart || edits.stream().anyMatch(e -> pos >= e.begin && pos < e.end)) continue; // Code removed or replaced.
			if (node instanceof ClassOrInterfaceType t) referencedNames.add(t.getNameAsString());
			else if (node instanceof NameExpr n) referencedNames.add(n.getNameAsString());
			else if (node instanceof AnnotationExpr a) referencedNames.add(a.getName().getIdentifier());
		}
	}

	private String applyEdits(int bodyStart) {
		edits.sort(Comparator.comparingInt(Edit::begin));
		StringBuilder sb = new StringBuilder();
		int pos = bodyStart;
		for (Edit edit : edits) {
			if (edit.begin < bodyStart) continue;
			if (edit.begin < pos) fail(path, "Internal error: overlapping transformations at offset " + edit.begin + ".");
			sb.append(src, pos, edit.begin).append(edit.text);
			pos = edit.end;
		}
		sb.append(src, pos, src.length());
		if (sb.length() > 0 && sb.charAt(sb.length() - 1) != '\n') sb.append('\n');
		return sb.toString();
	}

	private void computeLineStarts() {
		List<Integer> starts = new ArrayList<>();
		starts.add(0);
		for (int i = 0; i < src.length(); i++) if (src.charAt(i) == '\n') starts.add(i + 1);
		lineStarts = starts.stream().mapToInt(Integer::intValue).toArray();
	}

	private static com.github.javaparser.Position begin(Node node) {
		return node.getRange().map(r -> r.begin).orElseThrow();
	}

	private static com.github.javaparser.Position end(Node node) {
		return node.getRange().map((Range r) -> r.end).orElseThrow();
	}

	/** Convert a JavaParser position (1-based line and column, tab = 1 column) to an offset in src. */
	private int offset(com.github.javaparser.Position position) {
		return lineStarts[position.line - 1] + position.column - 1;
	}

	/** Safety check: positions must match the expected text before the source is modified. */
	private void check(int begin, int end, String expected) {
		if (end > src.length() || !src.substring(begin, end).equals(expected)) {
			fail(path, "Internal error: '" + expected + "' expected at offset " + begin + ".");
		}
	}

	@Override
	public String toString() {
		return path.toString();
	}
}
