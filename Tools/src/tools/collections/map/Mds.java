package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mds extends TreeMap<Double, String> {
	public Mds() {}
	public Mds(Map<Double, String> m) { super(m); }

	public static Mds of(Object... vals) {
		Mds m = new Mds();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).doubleValue(), (String) vals[i + 1]);
		return m;
	}

	public String getOrEmpty(double k) {
		String s = get(k);
		return s == null ? "" : s;
	}
}
