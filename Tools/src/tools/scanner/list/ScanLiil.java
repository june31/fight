package tools.scanner.list;

import tools.collections.multi.Liil;
import tools.scanner.Scan;
import tools.tuple.IIL;

public class ScanLiil {
	public static Liil read() { return read(Scan.readInt()); }

	public static Liil read(int size) {
		Liil l = new Liil();
		for (int i = 0; i < size; i++) l.add(new IIL(Scan.readInt(), Scan.readInt(), Scan.readLong()));
		return l;
	}

	public static Liil readRaw() {
		Liil l = new Liil();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) l.addAll(parse(line));
		} catch (Throwable t) {}
		return l;
	}

	public static Liil readLine() { return parse(Scan.readLine().strip()); }

	private static Liil parse(String line) {
		Liil l = new Liil();
		String[] vals = line.split("\\s+");
		for (int i = 0; i + 2 < vals.length; i += 3) l.add(new IIL(Integer.parseInt(vals[i]), Integer.parseInt(vals[i + 1]), Long.parseLong(vals[i + 2])));
		return l;
	}
}
