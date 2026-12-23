package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int32.Si;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Mosi<T> extends TreeMap<T, Si> {
	public void add(T k, int v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, int v) {
		Si c = get(k);
		return c != null && c.remove((Integer) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Si getOrEmpty(T k) {
		Si c = get(k);
		return c == null ? new Si() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Si getOrSetEmpty(T k) {
		Si c = get(k);
		if (c == null) {
			c = new Si();
			put(k, c);
		}
		return c;
	}
}
