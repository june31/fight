package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int64.Sl;

@SuppressWarnings("serial")
public class Mcsl extends TreeMap<Character, Sl> {
	public void add(char k, long v) { getOrSetEmpty(k).add(v); }

	public boolean remove(char k, long v) {
		Sl c = get(k);
		return c != null && c.remove((Long) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sl getOrEmpty(char k) {
		Sl c = get(k);
		return c == null ? new Sl() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sl getOrSetEmpty(char k) {
		Sl c = get(k);
		if (c == null) {
			c = new Sl();
			put(k, c);
		}
		return c;
	}
}
