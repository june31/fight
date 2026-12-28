package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpb extends TreeMap<Pos, Boolean> {
	public Mpb() {}
	public Mpb(Map<Pos, Boolean> m) { super(m); }

	public static Mpb of(Object... vals) {
		Mpb m = new Mpb();
		for (int i = 0; i < vals.length; i += 2) m.put((Pos) vals[i], (Boolean) vals[i + 1]);
		return m;
	}

	public Boolean get(int l, int c) { return get(new Pos(l, c)); }

	public Boolean put(int l, int c, boolean v) { return put(new Pos(l, c), v); }

	public boolean getOrFalse(Pos k) {
		Boolean v = get(k);
		return v != null && v;
	}

	public boolean getOrFalse(int l, int c) { return getOrFalse(new Pos(l, c)); }
}
