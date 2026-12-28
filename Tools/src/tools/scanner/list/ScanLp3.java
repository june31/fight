package tools.scanner.list;

import tools.collections.pos.Lp3;
import tools.scanner.Scan;
import tools.tuple.Pos3;

public class ScanLp3 {
	public static Lp3 read() { return read(Scan.readInt()); }

	public static Lp3 read(int size) {
		Lp3 l = new Lp3();
		for (int i = 0; i < size; i++) l.add(new Pos3(Scan.readInt(), Scan.readInt(), Scan.readInt()));
		return l;
	}

	public static Lp3 readRaw() {
		Lp3 l = new Lp3();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) l.addAll(parse(line));
		} catch (Throwable t) {}
		return l;
	}

	public static Lp3 readLine() { return parse(Scan.readLine().strip()); }

	private static Lp3 parse(String line) {
		Lp3 l = new Lp3();
		String[] vals = line.split("\\s+");
		for (int i = 0; i + 2 < vals.length; i += 3) l.add(new Pos3(Integer.parseInt(vals[i]), Integer.parseInt(vals[i + 1]), Integer.parseInt(vals[i + 2])));
		return l;
	}
}
