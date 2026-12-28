package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int64.Ll;

@SuppressWarnings("serial")
public class Mcll extends TreeMap<Character, Ll> {
	public void add(char k, long v) { getOrSetEmpty(k).add(v); }

	public boolean remove(char k, long v) {
		Ll c = get(k);
		return c != null && c.remove((Long) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ll getOrEmpty(char k) {
		Ll c = get(k);
		return c == null ? new Ll() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ll getOrSetEmpty(char k) {
		Ll c = get(k);
		if (c == null) {
			c = new Ll();
			put(k, c);
		}
		return c;
	}
}
