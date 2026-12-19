package pro.juin.aggro;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

/**
 * Copy text to the system clipboard.
 *
 * <p>On Linux, the AWT clipboard belongs to the Java process: its content may vanish when
 * Aggro exits. So wl-copy (Wayland), xclip or xsel (X11) are used when available.
 */
class SystemClipboard {

	/**
	 * Copy text to the clipboard.
	 *
	 * @param text the text
	 * @return a description of the method used, or null if the copy failed
	 */
	static String copy(String text) {
		String os = System.getProperty("os.name").toLowerCase();
		boolean linux = !os.contains("win") && !os.contains("mac");
		if (linux) {
			if (System.getenv("WAYLAND_DISPLAY") != null && run(text, "wl-copy")) return "wl-copy";
			if (System.getenv("DISPLAY") != null) {
				if (run(text, "xclip", "-selection", "clipboard")) return "xclip";
				if (run(text, "xsel", "--clipboard", "--input")) return "xsel";
			}
		}
		try {
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(text), null);
			return linux ? "AWT (install wl-clipboard or xclip if the clipboard is empty after Aggro exits)" : "AWT";
		} catch (RuntimeException | Error ex) {
			System.err.println("Clipboard is not available: " + ex);
			return null;
		}
	}

	private static boolean run(String text, String... command) {
		try {
			Process process = new ProcessBuilder(command)
					.redirectOutput(ProcessBuilder.Redirect.DISCARD)
					.redirectError(ProcessBuilder.Redirect.DISCARD)
					.start();
			try (OutputStream in = process.getOutputStream()) {
				in.write(text.getBytes(StandardCharsets.UTF_8));
			}
			return process.waitFor(5, TimeUnit.SECONDS) && process.exitValue() == 0;
		} catch (IOException ex) {
			return false; // Command not installed.
		} catch (InterruptedException ex) {
			Thread.currentThread().interrupt();
			return false;
		}
	}
}
