package tools.scanner.list;

import tools.collections.map.Msls;
import tools.scanner.Scan;

// One key and its values per line. The separators may be spaces or any of , ; : = -> (e.g. "a: b, c" or "a -> b c")
public class ScanMsls {
	public static Msls read() { return read(Scan.readInt()); }

	public static Msls read(int size) {
		Msls m = new Msls();
		for (int i = 0; i < size; i++) add(m, Scan.readLine());
		return m;
	}

	// Until an empty line
	public static Msls readRaw() {
		Msls m = new Msls();
		try {
			String line;
			while (!(line = Scan.readLine().strip()).isEmpty()) add(m, line);
		} catch (Throwable t) {}
		return m;
	}

	private static void add(Msls m, String line) {
		String[] vals = line.strip().split("(->|[\\s,;:=])+");
		String key = vals[0];
		m.getOrSetEmpty(key); // The key is kept even without any value
		for (int i = 1; i < vals.length; i++) m.add(key, vals[i]);
	}
}
