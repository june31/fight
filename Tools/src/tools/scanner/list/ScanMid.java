package tools.scanner.list;

import tools.collections.map.Mid;
import tools.scanner.Scan;

public class ScanMid {
	public static Mid read() { return read(Scan.readInt()); }

	public static Mid read(int size) {
		Mid m = new Mid();
		for (int i = 0; i < size; i++) m.put(Scan.readInt(), Scan.readDouble());
		return m;
	}

	// One key and its value per line, until an empty line
	public static Mid readRaw() {
		Mid m = new Mid();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) {
				String[] vals = line.split("\\s+", 2);
				m.put(Integer.parseInt(vals[0]), Double.parseDouble(vals[1]));
			}
		} catch (Throwable t) {}
		return m;
	}
}
