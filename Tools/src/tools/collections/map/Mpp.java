package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpp extends TreeMap<Pos, Pos> {
	public Mpp() {}
	public Mpp(Map<Pos, Pos> m) { super(m); }

	public static Mpp of(Object... vals) {
		Mpp m = new Mpp();
		for (int i = 0; i < vals.length; i += 2) m.put((Pos) vals[i], (Pos) vals[i + 1]);
		return m;
	}

	public Pos get(int l, int c) { return get(new Pos(l, c)); }

	public Pos put(int l, int c, Pos v) { return put(new Pos(l, c), v); }
}
