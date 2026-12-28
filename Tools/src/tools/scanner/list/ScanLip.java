package tools.scanner.list;

import tools.collections.multi.Lip;
import tools.scanner.Scan;
import tools.tuple.IP;
import tools.tuple.Pos;

public class ScanLip {
	public static Lip read() { return read(Scan.readInt()); }

	public static Lip read(int size) {
		Lip l = new Lip();
		for (int i = 0; i < size; i++) l.add(new IP(Scan.readInt(), new Pos(Scan.readInt(), Scan.readInt())));
		return l;
	}

	public static Lip readRaw() {
		Lip l = new Lip();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) l.addAll(parse(line));
		} catch (Throwable t) {}
		return l;
	}

	public static Lip readLine() { return parse(Scan.readLine().strip()); }

	private static Lip parse(String line) {
		Lip l = new Lip();
		String[] vals = line.split("\\s+");
		for (int i = 0; i + 2 < vals.length; i += 3) l.add(new IP(Integer.parseInt(vals[i]), new Pos(Integer.parseInt(vals[i + 1]), Integer.parseInt(vals[i + 2]))));
		return l;
	}
}
