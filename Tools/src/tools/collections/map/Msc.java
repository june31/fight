package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Msc extends TreeMap<String, Character> {
	public Msc() {}
	public Msc(Map<String, Character> m) { super(m); }

	public static Msc of(Object... vals) {
		Msc m = new Msc();
		for (int i = 0; i < vals.length; i += 2) m.put((String) vals[i], (Character) vals[i + 1]);
		return m;
	}
}
