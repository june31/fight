package tools.collections.map;

import java.util.TreeMap;

import tools.collections.string.Ls;

@SuppressWarnings("serial")
public class Mcls extends TreeMap<Character, Ls> {
	public void add(char k, String v) { getOrSetEmpty(k).add(v); }

	public boolean remove(char k, String v) {
		Ls c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ls getOrEmpty(char k) {
		Ls c = get(k);
		return c == null ? new Ls() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ls getOrSetEmpty(char k) {
		Ls c = get(k);
		if (c == null) {
			c = new Ls();
			put(k, c);
		}
		return c;
	}
}
