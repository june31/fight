package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mdp extends TreeMap<Double, Pos> {
	public Mdp() {}
	public Mdp(Map<Double, Pos> m) { super(m); }

	public static Mdp of(Object... vals) {
		Mdp m = new Mdp();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).doubleValue(), (Pos) vals[i + 1]);
		return m;
	}
}
