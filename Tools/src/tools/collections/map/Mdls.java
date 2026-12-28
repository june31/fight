package tools.collections.map;

import java.util.TreeMap;

import tools.collections.string.Ls;

@SuppressWarnings("serial")
public class Mdls extends TreeMap<Double, Ls> {
	public void add(double k, String v) { getOrSetEmpty(k).add(v); }

	public boolean remove(double k, String v) {
		Ls c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ls getOrEmpty(double k) {
		Ls c = get(k);
		return c == null ? new Ls() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ls getOrSetEmpty(double k) {
		Ls c = get(k);
		if (c == null) {
			c = new Ls();
			put(k, c);
		}
		return c;
	}
}
