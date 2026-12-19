package tools.scanner.list;

import tools.collections.character.Lc;
import tools.scanner.Scan;

public class ScanLc {
	// Characters of the rest of the line.
	public static Lc readLine() { return new Lc(Scan.readLine().toCharArray()); }

	// Characters of the next token.
	public static Lc readString() { return new Lc(Scan.readString().toCharArray()); }

	// Characters of all lines until an empty line or the end of the input (line breaks excluded).
	public static Lc readRaw() {
		Lc l = new Lc();
		try {
			String line;
			while (!(line = Scan.readLine()).isEmpty()) for (char c: line.toCharArray()) l.add(c);
		} catch (Throwable t) {}
		return l;
	}
}
