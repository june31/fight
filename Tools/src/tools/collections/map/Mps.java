package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mps extends TreeMap<Pos, String> {
	public Mps() {}
	public Mps(Map<Pos, String> m) { super(m); }

	public static Mps of(Object... vals) {
		Mps m = new Mps();
		for (int i = 0; i < vals.length; i += 2) m.put((Pos) vals[i], (String) vals[i + 1]);
		return m;
	}

	public String get(int l, int c) { return get(new Pos(l, c)); }

	public String put(int l, int c, String v) { return put(new Pos(l, c), v); }

	public String getOrEmpty(Pos k) {
		String s = get(k);
		return s == null ? "" : s;
	}
}
