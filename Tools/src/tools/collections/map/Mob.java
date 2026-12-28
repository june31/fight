package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Mob<T> extends TreeMap<T, Boolean> {
	public Mob() {}
	public Mob(Map<T, Boolean> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mob<T> of(Object... vals) {
		Mob<T> m = new Mob<>();
		for (int i = 0; i < vals.length; i += 2) m.put((T) vals[i], (Boolean) vals[i + 1]);
		return m;
	}

	public boolean getOrFalse(T k) {
		Boolean v = get(k);
		return v != null && v;
	}
}
