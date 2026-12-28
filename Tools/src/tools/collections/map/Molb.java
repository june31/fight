package tools.collections.map;

import java.util.TreeMap;

import tools.collections.bool.Lb;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Molb<T> extends TreeMap<T, Lb> {
	public void add(T k, boolean v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, boolean v) {
		Lb c = get(k);
		return c != null && c.remove((Boolean) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lb getOrEmpty(T k) {
		Lb c = get(k);
		return c == null ? new Lb() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lb getOrSetEmpty(T k) {
		Lb c = get(k);
		if (c == null) {
			c = new Lb();
			put(k, c);
		}
		return c;
	}
}
