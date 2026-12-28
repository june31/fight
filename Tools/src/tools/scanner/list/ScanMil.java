package tools.scanner.list;

import tools.collections.map.Mil;
import tools.scanner.Scan;

public class ScanMil {
	public static Mil read() { return read(Scan.readInt()); }

	public static Mil read(int size) {
		Mil m = new Mil();
		for (int i = 0; i < size; i++) m.put(Scan.readInt(), Scan.readLong());
		return m;
	}

	// One key and its value per line, until an empty line
	public static Mil readRaw() {
		Mil m = new Mil();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) {
				String[] vals = line.split("\\s+", 2);
				m.put(Integer.parseInt(vals[0]), Long.parseLong(vals[1]));
			}
		} catch (Throwable t) {}
		return m;
	}
}
