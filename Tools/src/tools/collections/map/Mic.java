package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mic extends TreeMap<Integer, Character> {
	public Mic() {}
	public Mic(Map<Integer, Character> m) { super(m); }

	public static Mic of(Object... vals) {
		Mic m = new Mic();
		for (int i = 0; i < vals.length; i += 2) m.put((Integer) vals[i], (Character) vals[i + 1]);
		return m;
	}
}
