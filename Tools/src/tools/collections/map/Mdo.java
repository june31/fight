package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mdo<T> extends TreeMap<Double, T> {
	public Mdo() {}
	public Mdo(Map<Double, T> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mdo<T> of(Object... vals) {
		Mdo<T> m = new Mdo<>();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).doubleValue(), (T) vals[i + 1]);
		return m;
	}
}
