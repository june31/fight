package tools.scanner.list;

import tools.collections.multi.Lpi;
import tools.scanner.Scan;
import tools.tuple.PI;
import tools.tuple.Pos;

public class ScanLpi {
	public static Lpi read() { return read(Scan.readInt()); }

	public static Lpi read(int size) {
		Lpi l = new Lpi();
		for (int i = 0; i < size; i++) l.add(new PI(new Pos(Scan.readInt(), Scan.readInt()), Scan.readInt()));
		return l;
	}

	public static Lpi readRaw() {
		Lpi l = new Lpi();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) l.addAll(parse(line));
		} catch (Throwable t) {}
		return l;
	}

	public static Lpi readLine() { return parse(Scan.readLine().strip()); }

	private static Lpi parse(String line) {
		Lpi l = new Lpi();
		String[] vals = line.split("\\s+");
		for (int i = 0; i + 2 < vals.length; i += 3) l.add(new PI(new Pos(Integer.parseInt(vals[i]), Integer.parseInt(vals[i + 1])), Integer.parseInt(vals[i + 2])));
		return l;
	}
}
