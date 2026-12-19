package tools.scanner.list;

import tools.collections.multi.Lls;
import tools.scanner.Scan;
import tools.tuple.LS;

public class ScanLls {
	// Number of pairs, then the pairs.
	public static Lls read() { return read(Scan.readInt()); }

	public static Lls read(int size) {
		Lls l = new Lls();
		for (int i = 0; i < size; i++) l.add(new LS(Scan.readLong(), Scan.readString()));
		return l;
	}

	// All pairs until an empty line or the end of the input.
	public static Lls readRaw() {
		Lls l = new Lls();
		try {
			String line;
			while (!(line = Scan.readLine()).isBlank()) {
				String[] vals = line.strip().split("\\s+");
				for (int i = 0; i + 1 < vals.length; i += 2) l.add(new LS(Long.parseLong(vals[i]), vals[i + 1]));
			}
		} catch (Throwable t) {}
		return l;
	}

	// All pairs of one line.
	public static Lls readLine() {
		Lls l = new Lls();
		String[] vals = Scan.readLine().strip().split("\\s+");
		for (int i = 0; i + 1 < vals.length; i += 2) l.add(new LS(Long.parseLong(vals[i]), vals[i + 1]));
		return l;
	}
}
