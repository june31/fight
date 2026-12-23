package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int32.Si;

@SuppressWarnings("serial")
public class Misi extends TreeMap<Integer, Si> {
	public void add(int k, int v) { getOrSetEmpty(k).add(v); }

	public boolean remove(int k, int v) {
		Si c = get(k);
		return c != null && c.remove((Integer) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Si getOrEmpty(int k) {
		Si c = get(k);
		return c == null ? new Si() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Si getOrSetEmpty(int k) {
		Si c = get(k);
		if (c == null) {
			c = new Si();
			put(k, c);
		}
		return c;
	}
}
