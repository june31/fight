package tools.collections.map;

import java.util.TreeMap;

import tools.collections.string.Ss;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Moss<T> extends TreeMap<T, Ss> {
	public void add(T k, String v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, String v) {
		Ss c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ss getOrEmpty(T k) {
		Ss c = get(k);
		return c == null ? new Ss() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ss getOrSetEmpty(T k) {
		Ss c = get(k);
		if (c == null) {
			c = new Ss();
			put(k, c);
		}
		return c;
	}
}
