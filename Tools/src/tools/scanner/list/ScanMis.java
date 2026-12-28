package tools.scanner.list;

import tools.collections.map.Mis;
import tools.scanner.Scan;

public class ScanMis {
	public static Mis read() { return read(Scan.readInt()); }

	public static Mis read(int size) {
		Mis m = new Mis();
		for (int i = 0; i < size; i++) m.put(Scan.readInt(), Scan.readString());
		return m;
	}

	// One key and its value per line, until an empty line. The value may contain spaces.
	public static Mis readRaw() {
		Mis m = new Mis();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) {
				String[] vals = line.split("\\s+", 2);
				m.put(Integer.parseInt(vals[0]), vals[1]);
			}
		} catch (Throwable t) {}
		return m;
	}
}
