package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int32.Si;

@SuppressWarnings("serial")
public class Mdsi extends TreeMap<Double, Si> {
	public void add(double k, int v) { getOrSetEmpty(k).add(v); }

	public boolean remove(double k, int v) {
		Si c = get(k);
		return c != null && c.remove((Integer) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Si getOrEmpty(double k) {
		Si c = get(k);
		return c == null ? new Si() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Si getOrSetEmpty(double k) {
		Si c = get(k);
		if (c == null) {
			c = new Si();
			put(k, c);
		}
		return c;
	}
}
