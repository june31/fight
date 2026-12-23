package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mlo<T> extends TreeMap<Long, T> {
	public Mlo() {}
	public Mlo(Map<Long, T> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mlo<T> of(Object... vals) {
		Mlo<T> m = new Mlo<>();
		for (int i = 0; i < vals.length; i += 2) m.put((Long) vals[i], (T) vals[i + 1]);
		return m;
	}
}
