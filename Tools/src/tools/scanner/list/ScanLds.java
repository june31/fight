package tools.scanner.list;

import tools.collections.multi.Lds;
import tools.scanner.Scan;
import tools.tuple.DS;

public class ScanLds {
	// Number of pairs, then the pairs.
	public static Lds read() { return read(Scan.readInt()); }

	public static Lds read(int size) {
		Lds l = new Lds();
		for (int i = 0; i < size; i++) l.add(new DS(Scan.readDouble(), Scan.readString()));
		return l;
	}

	// All pairs until an empty line or the end of the input.
	public static Lds readRaw() {
		Lds l = new Lds();
		try {
			String line;
			while (!(line = Scan.readLine()).isBlank()) {
				String[] vals = line.strip().split("\\s+");
				for (int i = 0; i + 1 < vals.length; i += 2) l.add(new DS(Double.parseDouble(vals[i]), vals[i + 1]));
			}
		} catch (Throwable t) {}
		return l;
	}

	// All pairs of one line.
	public static Lds readLine() {
		Lds l = new Lds();
		String[] vals = Scan.readLine().strip().split("\\s+");
		for (int i = 0; i + 1 < vals.length; i += 2) l.add(new DS(Double.parseDouble(vals[i]), vals[i + 1]));
		return l;
	}
}
