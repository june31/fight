package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mio<T> extends TreeMap<Integer, T> {
	public Mio() {}
	public Mio(Map<Integer, T> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mio<T> of(Object... vals) {
		Mio<T> m = new Mio<>();
		for (int i = 0; i < vals.length; i += 2) m.put((Integer) vals[i], (T) vals[i + 1]);
		return m;
	}
}
