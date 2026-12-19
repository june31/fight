package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mls extends TreeMap<Long, String> {
	public Mls() {}
	public Mls(Map<Long, String> m) { super(m); }
	
	public static Mls of(Object... vals) {
		Mls m = new Mls();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((Long) vals[i], (String) vals[i + 1]);
		}
		return m;
	}

	public String getOrEmpty(long l) {
		String s = get(l);
		return s == null ? "" : s;
	}
}
