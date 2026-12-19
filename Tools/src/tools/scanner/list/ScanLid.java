package tools.scanner.list;

import tools.collections.multi.Lid;
import tools.scanner.Scan;
import tools.tuple.ID;

public class ScanLid {
	// Number of pairs, then the pairs.
	public static Lid read() { return read(Scan.readInt()); }

	public static Lid read(int size) {
		Lid l = new Lid();
		for (int i = 0; i < size; i++) l.add(new ID(Scan.readInt(), Scan.readDouble()));
		return l;
	}

	// All pairs until an empty line or the end of the input.
	public static Lid readRaw() {
		Lid l = new Lid();
		try {
			String line;
			while (!(line = Scan.readLine()).isBlank()) {
				String[] vals = line.strip().split("\\s+");
				for (int i = 0; i + 1 < vals.length; i += 2) l.add(new ID(Integer.parseInt(vals[i]), Double.parseDouble(vals[i + 1])));
			}
		} catch (Throwable t) {}
		return l;
	}

	// All pairs of one line.
	public static Lid readLine() {
		Lid l = new Lid();
		String[] vals = Scan.readLine().strip().split("\\s+");
		for (int i = 0; i + 1 < vals.length; i += 2) l.add(new ID(Integer.parseInt(vals[i]), Double.parseDouble(vals[i + 1])));
		return l;
	}
}
