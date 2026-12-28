package tools.scanner.list;

import tools.collections.map.Mss;
import tools.scanner.Scan;

public class ScanMss {
	public static Mss read() { return read(Scan.readInt()); }

	public static Mss read(int size) {
		Mss m = new Mss();
		for (int i = 0; i < size; i++) m.put(Scan.readString(), Scan.readString());
		return m;
	}

	// One key and its value per line, until an empty line. The key may contain spaces.
	public static Mss readRaw() {
		Mss m = new Mss();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) {
				String[] vals = line.split("\\s+(?=\\S+$)");
				m.put(vals[0], vals[1]);
			}
		} catch (Throwable t) {}
		return m;
	}
}
