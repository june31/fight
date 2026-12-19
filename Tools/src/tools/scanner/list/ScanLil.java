package tools.scanner.list;

import tools.collections.multi.Lil;
import tools.scanner.Scan;
import tools.tuple.IL;

public class ScanLil {
	// Number of pairs, then the pairs.
	public static Lil read() { return read(Scan.readInt()); }

	public static Lil read(int size) {
		Lil l = new Lil();
		for (int i = 0; i < size; i++) l.add(new IL(Scan.readInt(), Scan.readLong()));
		return l;
	}

	// All pairs until an empty line or the end of the input.
	public static Lil readRaw() {
		Lil l = new Lil();
		try {
			String line;
			while (!(line = Scan.readLine()).isBlank()) {
				String[] vals = line.strip().split("\\s+");
				for (int i = 0; i + 1 < vals.length; i += 2) l.add(new IL(Integer.parseInt(vals[i]), Long.parseLong(vals[i + 1])));
			}
		} catch (Throwable t) {}
		return l;
	}

	// All pairs of one line.
	public static Lil readLine() {
		Lil l = new Lil();
		String[] vals = Scan.readLine().strip().split("\\s+");
		for (int i = 0; i + 1 < vals.length; i += 2) l.add(new IL(Integer.parseInt(vals[i]), Long.parseLong(vals[i + 1])));
		return l;
	}
}
