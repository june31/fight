package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mlp extends TreeMap<Long, Pos> {
	public Mlp() {}
	public Mlp(Map<Long, Pos> m) { super(m); }

	public static Mlp of(Object... vals) {
		Mlp m = new Mlp();
		for (int i = 0; i < vals.length; i += 2) m.put((Long) vals[i], (Pos) vals[i + 1]);
		return m;
	}
}
