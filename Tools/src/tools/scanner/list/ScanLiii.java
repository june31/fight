package tools.scanner.list;

import tools.collections.multi.Liii;
import tools.scanner.Scan;
import tools.tuple.III;

public class ScanLiii {
	public static Liii read() { return read(Scan.readInt()); }
	public static Liii read(int size) { 
		Liii l = new Liii();
		for (int i = 0; i < size; i++) l.add(new III(Scan.readInt(), Scan.readInt(), Scan.readInt()));
		return l;
	}
	public static Liii readRaw() {
		Liii l = new Liii();
		try {
			int[] vals;
			while ((vals = Scan.readIntLine()).length != 0) for (int i = 0; i + 2 < vals.length; i += 3) l.add(new III(vals[i], vals[i + 1], vals[i + 2]));
		} catch (Throwable t) {}
		return l;
	}

	public static Liii readLine() {
		Liii l = new Liii();
		int[] vals = Scan.readIntLine();
		for (int i = 0; i < vals.length; i += 3)
			l.add(new III(vals[i], vals[i + 1], vals[i + 2]));
		return l;
	}
}
