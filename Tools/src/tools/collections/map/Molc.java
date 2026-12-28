package tools.collections.map;

import java.util.TreeMap;

import tools.collections.character.Lc;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Molc<T> extends TreeMap<T, Lc> {
	public void add(T k, char v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, char v) {
		Lc c = get(k);
		return c != null && c.remove((Character) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lc getOrEmpty(T k) {
		Lc c = get(k);
		return c == null ? new Lc() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lc getOrSetEmpty(T k) {
		Lc c = get(k);
		if (c == null) {
			c = new Lc();
			put(k, c);
		}
		return c;
	}
}
