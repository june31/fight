package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mcs extends TreeMap<Character, String> {
	public Mcs() {}
	public Mcs(Map<Character, String> m) { super(m); }

	public static Mcs of(Object... vals) {
		Mcs m = new Mcs();
		for (int i = 0; i < vals.length; i += 2) m.put((Character) vals[i], (String) vals[i + 1]);
		return m;
	}

	public String getOrEmpty(char k) {
		String s = get(k);
		return s == null ? "" : s;
	}
}
