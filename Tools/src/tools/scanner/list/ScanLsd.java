package tools.scanner.list;

import tools.collections.multi.Lsd;
import tools.scanner.Scan;
import tools.tuple.SD;

public class ScanLsd {
	// Number of pairs, then the pairs.
	public static Lsd read() { return read(Scan.readInt()); }

	public static Lsd read(int size) {
		Lsd l = new Lsd();
		for (int i = 0; i < size; i++) l.add(new SD(Scan.readString(), Scan.readDouble()));
		return l;
	}

	// All pairs until an empty line or the end of the input.
	public static Lsd readRaw() {
		Lsd l = new Lsd();
		try {
			String line;
			while (!(line = Scan.readLine()).isBlank()) {
				String[] vals = line.strip().split("\\s+");
				for (int i = 0; i + 1 < vals.length; i += 2) l.add(new SD(vals[i], Double.parseDouble(vals[i + 1])));
			}
		} catch (Throwable t) {}
		return l;
	}

	// All pairs of one line.
	public static Lsd readLine() {
		Lsd l = new Lsd();
		String[] vals = Scan.readLine().strip().split("\\s+");
		for (int i = 0; i + 1 < vals.length; i += 2) l.add(new SD(vals[i], Double.parseDouble(vals[i + 1])));
		return l;
	}
}
