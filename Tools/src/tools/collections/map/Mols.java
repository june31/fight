package tools.collections.map;

import java.util.TreeMap;

import tools.collections.string.Ls;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Mols<T> extends TreeMap<T, Ls> {
	public void add(T k, String v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, String v) {
		Ls c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ls getOrEmpty(T k) {
		Ls c = get(k);
		return c == null ? new Ls() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ls getOrSetEmpty(T k) {
		Ls c = get(k);
		if (c == null) {
			c = new Ls();
			put(k, c);
		}
		return c;
	}
}
