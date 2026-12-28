package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mlb extends TreeMap<Long, Boolean> {
	public Mlb() {}
	public Mlb(Map<Long, Boolean> m) { super(m); }

	public static Mlb of(Object... vals) {
		Mlb m = new Mlb();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).longValue(), (Boolean) vals[i + 1]);
		return m;
	}

	public boolean getOrFalse(long k) {
		Boolean v = get(k);
		return v != null && v;
	}
}
