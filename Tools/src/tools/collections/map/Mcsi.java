package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int32.Si;

@SuppressWarnings("serial")
public class Mcsi extends TreeMap<Character, Si> {
	public void add(char k, int v) { getOrSetEmpty(k).add(v); }

	public boolean remove(char k, int v) {
		Si c = get(k);
		return c != null && c.remove((Integer) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Si getOrEmpty(char k) {
		Si c = get(k);
		return c == null ? new Si() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Si getOrSetEmpty(char k) {
		Si c = get(k);
		if (c == null) {
			c = new Si();
			put(k, c);
		}
		return c;
	}
}
