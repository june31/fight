package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int64.Sl;

@SuppressWarnings("serial")
public class Mdsl extends TreeMap<Double, Sl> {
	public void add(double k, long v) { getOrSetEmpty(k).add(v); }

	public boolean remove(double k, long v) {
		Sl c = get(k);
		return c != null && c.remove((Long) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sl getOrEmpty(double k) {
		Sl c = get(k);
		return c == null ? new Sl() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sl getOrSetEmpty(double k) {
		Sl c = get(k);
		if (c == null) {
			c = new Sl();
			put(k, c);
		}
		return c;
	}
}
