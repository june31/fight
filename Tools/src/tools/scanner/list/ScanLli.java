package tools.scanner.list;

import tools.collections.multi.Lli;
import tools.scanner.Scan;
import tools.tuple.LI;

public class ScanLli {
	// Number of pairs, then the pairs.
	public static Lli read() { return read(Scan.readInt()); }

	public static Lli read(int size) {
		Lli l = new Lli();
		for (int i = 0; i < size; i++) l.add(new LI(Scan.readLong(), Scan.readInt()));
		return l;
	}

	// All pairs until an empty line or the end of the input.
	public static Lli readRaw() {
		Lli l = new Lli();
		try {
			String line;
			while (!(line = Scan.readLine()).isBlank()) {
				String[] vals = line.strip().split("\\s+");
				for (int i = 0; i + 1 < vals.length; i += 2) l.add(new LI(Long.parseLong(vals[i]), Integer.parseInt(vals[i + 1])));
			}
		} catch (Throwable t) {}
		return l;
	}

	// All pairs of one line.
	public static Lli readLine() {
		Lli l = new Lli();
		String[] vals = Scan.readLine().strip().split("\\s+");
		for (int i = 0; i + 1 < vals.length; i += 2) l.add(new LI(Long.parseLong(vals[i]), Integer.parseInt(vals[i + 1])));
		return l;
	}
}
