package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int64.Ll;

@SuppressWarnings("serial")
public class Mlll extends TreeMap<Long, Ll> {
	public void add(long k, long v) { getOrSetEmpty(k).add(v); }

	public boolean remove(long k, long v) {
		Ll c = get(k);
		return c != null && c.remove((Long) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ll getOrEmpty(long k) {
		Ll c = get(k);
		return c == null ? new Ll() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ll getOrSetEmpty(long k) {
		Ll c = get(k);
		if (c == null) {
			c = new Ll();
			put(k, c);
		}
		return c;
	}
}
