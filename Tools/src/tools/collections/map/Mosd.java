package tools.collections.map;

import java.util.TreeMap;

import tools.collections.float64.Sd;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Mosd<T> extends TreeMap<T, Sd> {
	public void add(T k, double v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, double v) {
		Sd c = get(k);
		return c != null && c.remove((Double) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sd getOrEmpty(T k) {
		Sd c = get(k);
		return c == null ? new Sd() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sd getOrSetEmpty(T k) {
		Sd c = get(k);
		if (c == null) {
			c = new Sd();
			put(k, c);
		}
		return c;
	}
}
