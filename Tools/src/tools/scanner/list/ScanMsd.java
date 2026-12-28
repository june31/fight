package tools.scanner.list;

import tools.collections.map.Msd;
import tools.scanner.Scan;

public class ScanMsd {
	public static Msd read() { return read(Scan.readInt()); }

	public static Msd read(int size) {
		Msd m = new Msd();
		for (int i = 0; i < size; i++) m.put(Scan.readString(), Scan.readDouble());
		return m;
	}

	// One key and its value per line, until an empty line. The key may contain spaces.
	public static Msd readRaw() {
		Msd m = new Msd();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) {
				String[] vals = line.split("\\s+(?=\\S+$)");
				m.put(vals[0], Double.parseDouble(vals[1]));
			}
		} catch (Throwable t) {}
		return m;
	}
}
