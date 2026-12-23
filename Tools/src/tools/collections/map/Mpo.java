package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpo<T> extends TreeMap<Pos, T> {
	public Mpo() {}
	public Mpo(Map<Pos, T> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mpo<T> of(Object... vals) {
		Mpo<T> m = new Mpo<>();
		for (int i = 0; i < vals.length; i += 2) m.put((Pos) vals[i], (T) vals[i + 1]);
		return m;
	}

	public T get(int l, int c) { return get(new Pos(l, c)); }

	public T put(int l, int c, T v) { return put(new Pos(l, c), v); }
}
