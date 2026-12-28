package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mib extends TreeMap<Integer, Boolean> {
	public Mib() {}
	public Mib(Map<Integer, Boolean> m) { super(m); }

	public static Mib of(Object... vals) {
		Mib m = new Mib();
		for (int i = 0; i < vals.length; i += 2) m.put((Integer) vals[i], (Boolean) vals[i + 1]);
		return m;
	}

	public boolean getOrFalse(int k) {
		Boolean v = get(k);
		return v != null && v;
	}
}
