package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Mop<T> extends TreeMap<T, Pos> {
	public Mop() {}
	public Mop(Map<T, Pos> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mop<T> of(Object... vals) {
		Mop<T> m = new Mop<>();
		for (int i = 0; i < vals.length; i += 2) m.put((T) vals[i], (Pos) vals[i + 1]);
		return m;
	}
}
