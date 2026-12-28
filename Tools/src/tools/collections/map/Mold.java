package tools.collections.map;

import java.util.TreeMap;

import tools.collections.float64.Ld;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Mold<T> extends TreeMap<T, Ld> {
	public void add(T k, double v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, double v) {
		Ld c = get(k);
		return c != null && c.remove((Double) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ld getOrEmpty(T k) {
		Ld c = get(k);
		return c == null ? new Ld() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ld getOrSetEmpty(T k) {
		Ld c = get(k);
		if (c == null) {
			c = new Ld();
			put(k, c);
		}
		return c;
	}
}
