package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Msb extends TreeMap<String, Boolean> {
	public Msb() {}
	public Msb(Map<String, Boolean> m) { super(m); }

	public static Msb of(Object... vals) {
		Msb m = new Msb();
		for (int i = 0; i < vals.length; i += 2) m.put((String) vals[i], (Boolean) vals[i + 1]);
		return m;
	}

	public boolean getOrFalse(String k) {
		Boolean v = get(k);
		return v != null && v;
	}
}
