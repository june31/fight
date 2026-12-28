package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mdb extends TreeMap<Double, Boolean> {
	public Mdb() {}
	public Mdb(Map<Double, Boolean> m) { super(m); }

	public static Mdb of(Object... vals) {
		Mdb m = new Mdb();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).doubleValue(), (Boolean) vals[i + 1]);
		return m;
	}

	public boolean getOrFalse(double k) {
		Boolean v = get(k);
		return v != null && v;
	}
}
