package tools.collections.map;

import java.util.TreeMap;

import tools.collections.float64.Ld;

@SuppressWarnings("serial")
public class Mlld extends TreeMap<Long, Ld> {
	public void add(long k, double v) { getOrSetEmpty(k).add(v); }

	public boolean remove(long k, double v) {
		Ld c = get(k);
		return c != null && c.remove((Double) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ld getOrEmpty(long k) {
		Ld c = get(k);
		return c == null ? new Ld() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ld getOrSetEmpty(long k) {
		Ld c = get(k);
		if (c == null) {
			c = new Ld();
			put(k, c);
		}
		return c;
	}
}
