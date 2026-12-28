package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mco<T> extends TreeMap<Character, T> {
	public Mco() {}
	public Mco(Map<Character, T> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mco<T> of(Object... vals) {
		Mco<T> m = new Mco<>();
		for (int i = 0; i < vals.length; i += 2) m.put((Character) vals[i], (T) vals[i + 1]);
		return m;
	}
}
