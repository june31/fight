package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Moc<T> extends TreeMap<T, Character> {
	public Moc() {}
	public Moc(Map<T, Character> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Moc<T> of(Object... vals) {
		Moc<T> m = new Moc<>();
		for (int i = 0; i < vals.length; i += 2) m.put((T) vals[i], (Character) vals[i + 1]);
		return m;
	}
}
