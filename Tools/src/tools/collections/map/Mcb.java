package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mcb extends TreeMap<Character, Boolean> {
	public Mcb() {}
	public Mcb(Map<Character, Boolean> m) { super(m); }

	public static Mcb of(Object... vals) {
		Mcb m = new Mcb();
		for (int i = 0; i < vals.length; i += 2) m.put((Character) vals[i], (Boolean) vals[i + 1]);
		return m;
	}

	public boolean getOrFalse(char k) {
		Boolean v = get(k);
		return v != null && v;
	}
}
