package pro.juin.aggro;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

/**
 * Configuration read from "aggro.properties" (in the working directory, i.e. the Aggro project).
 * Every key is optional; relative paths are relative to the working directory.
 */
class AggroProperties extends AggroCommon {

	static final String FILE_NAME = "aggro.properties";

	private static final Map<String, String> DEFAULTS = Map.of(
			"tools", "../Tools/src",
			"output", "out",
			"scanner", "Scan, INPUT, System.in",
			"replace", "",
			"encoding", "UTF-8");

	private static boolean initialized = false;

	private static List<File> toolDirectories;
	private static File outputDir;
	private static String scannerClassName;
	private static String scannerConstantName;
	private static String scannerConstantValue;
	private static Map<String, String> replacements;
	private static Charset encoding;

	/**
	 * Initialize properties by reading "aggro.properties". Subsequent calls do nothing.
	 */
	public static synchronized void init() {
		if (initialized) return;
		Properties props = new Properties();
		Path file = Path.of(FILE_NAME);
		if (Files.isRegularFile(file)) {
			try (InputStream stream = Files.newInputStream(file)) {
				props.load(stream);
			} catch (IOException ex) {
				fail("Could not load \"" + FILE_NAME + "\".", ex);
			}
		}

		Set<String> unknown = new java.util.TreeSet<>(props.stringPropertyNames());
		unknown.removeAll(DEFAULTS.keySet());
		if (!unknown.isEmpty()) {
			fail("Unknown key(s) in " + FILE_NAME + ": " + unknown + ". Allowed keys: " + new java.util.TreeSet<>(DEFAULTS.keySet()) + ".");
		}

		toolDirectories = new ArrayList<>();
		for (String rawTool : get(props, "tools").split(",")) {
			File dir = new File(rawTool.strip());
			if (!dir.isDirectory()) fail("In " + FILE_NAME + ", tools shall refer to a list of existing source directories: " + dir.getAbsolutePath());
			toolDirectories.add(dir);
		}

		outputDir = new File(get(props, "output"));
		if (!outputDir.isDirectory() && !outputDir.mkdirs()) {
			fail("In " + FILE_NAME + ", output directory could not be created: " + outputDir.getAbsolutePath());
		}

		String[] rawScanner = get(props, "scanner").split(",", 3);
		if (rawScanner.length != 3) fail("In " + FILE_NAME + ", scanner value format is incorrect.");
		scannerClassName = rawScanner[0].strip();
		scannerConstantName = rawScanner[1].strip();
		scannerConstantValue = rawScanner[2].strip();

		replacements = new LinkedHashMap<>();
		String rawReplace = get(props, "replace");
		if (!rawReplace.isEmpty()) {
			for (String s : rawReplace.split(",")) {
				String[] tk = s.strip().split(":");
				if (tk.length != 2) fail("In " + FILE_NAME + ", replacements shall be in the form 'old.pack.Class1:new.pack.Class2'.");
				replacements.put(tk[0].strip(), tk[1].strip());
			}
		}

		try {
			encoding = Charset.forName(get(props, "encoding"));
		} catch (RuntimeException ex) {
			fail("In " + FILE_NAME + ", unknown encoding: " + get(props, "encoding"));
		}
		initialized = true;
	}

	private static String get(Properties props, String key) {
		return props.getProperty(key, DEFAULTS.get(key)).strip();
	}

	/** @return the output dir (created if needed) */
	public static File getOutputDir() {
		return outputDir;
	}

	/** @return the tool source directories */
	public static List<File> getToolDirectories() {
		return toolDirectories;
	}

	/** @return the scanner class name */
	public static String getScannerClassName() {
		return scannerClassName;
	}

	/** @return the scanner constant name */
	public static String getScannerConstantName() {
		return scannerConstantName;
	}

	/** @return the scanner constant value */
	public static String getScannerConstantValue() {
		return scannerConstantValue;
	}

	/** @return all class replacements */
	public static Map<String, String> getReplacements() {
		return replacements;
	}

	/** @return the source file encoding */
	public static Charset getEncoding() {
		return encoding;
	}
}
