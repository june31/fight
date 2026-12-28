package tools.scanner.list;

import tools.collections.map.Msl;
import tools.scanner.Scan;

public class ScanMsl {
	public static Msl read() { return read(Scan.readInt()); }

	public static Msl read(int size) {
		Msl m = new Msl();
		for (int i = 0; i < size; i++) m.put(Scan.readString(), Scan.readLong());
		return m;
	}

	// One key and its value per line, until an empty line. The key may contain spaces.
	public static Msl readRaw() {
		Msl m = new Msl();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) {
				String[] vals = line.split("\\s+(?=\\S+$)");
				m.put(vals[0], Long.parseLong(vals[1]));
			}
		} catch (Throwable t) {}
		return m;
	}
}
