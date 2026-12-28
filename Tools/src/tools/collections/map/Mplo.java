package tools.collections.map;

import java.util.TreeMap;

import tools.collections.object.Lo;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mplo<T> extends TreeMap<Pos, Lo<T>> {
	public void add(Pos k, T v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Pos k, T v) {
		Lo<T> c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lo<T> getOrEmpty(Pos k) {
		Lo<T> c = get(k);
		return c == null ? new Lo<>() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lo<T> getOrSetEmpty(Pos k) {
		Lo<T> c = get(k);
		if (c == null) {
			c = new Lo<>();
			put(k, c);
		}
		return c;
	}
}
