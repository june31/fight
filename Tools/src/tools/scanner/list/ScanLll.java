package tools.scanner.list;

import tools.collections.int32.L;
import tools.collections.multi.Lll;
import tools.scanner.Scan;
import tools.tuple.LL;

public class ScanLll {
	public static Lll read() { return read(Scan.readInt()); }
	public static Lll read(int size) { 
		Lll l = new Lll();
		for (int i = 0; i < size; i++) l.add(new LL(Scan.readLong(), Scan.readLong()));
		return l;
	}
	public static Lll readRaw() {
		Lll l = new Lll();
		try {
			long[] vals;
			while ((vals = Scan.readLongLine()).length != 0) for (int i = 0; i + 1 < vals.length; i += 2) l.add(new LL(vals[i], vals[i + 1]));
		} catch (Throwable t) {}
		return l;
	}
	
	public static Lll readTimeIntervals(int size) {
		Lll lr = new Lll();
		for (int i = 0; i < size; i++) {
			L l = ScanL.readLine();
			lr.add(l.get(0) * 60 + l.get(1), l.get(2) * 60 + l.get(3));
		}
		return lr;
	}

	public static Lll readLine() {
		Lll l = new Lll();
		long[] vals = Scan.readLongLine();
		for (int i = 0; i < vals.length; i += 2)
			l.add(new LL(vals[i], vals[i + 1]));
		return l;
	}
}
