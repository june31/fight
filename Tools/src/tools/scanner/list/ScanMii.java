package tools.scanner.list;

import tools.collections.map.Mii;
import tools.scanner.Scan;

public class ScanMii {
	public static Mii read() { return read(Scan.readInt()); }

	public static Mii read(int size) {
		Mii m = new Mii();
		for (int i = 0; i < size; i++) m.put(Scan.readInt(), Scan.readInt());
		return m;
	}

	// One key and its value per line, until an empty line
	public static Mii readRaw() {
		Mii m = new Mii();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) {
				String[] vals = line.split("\\s+", 2);
				m.put(Integer.parseInt(vals[0]), Integer.parseInt(vals[1]));
			}
		} catch (Throwable t) {}
		return m;
	}
}
