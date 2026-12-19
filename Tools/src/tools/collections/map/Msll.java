package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int64.Ll;

@SuppressWarnings("serial")
public class Msll extends TreeMap<String, Ll> {
	public void add(String k, long v) {
		Ll l = get(k);
		if (l == null) {
			l = new Ll();
			put(k, l);
		}
		l.add(v);
	}

	public boolean remove(String k, long v) {
		Ll l = get(k);
		if (l != null) return l.remove((Long) v);
		return false;
	}

	public Ll getOrEmpty(String k) {
		Ll l = get(k);
		if (l == null) l = new Ll();
		return l;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ll getOrSetEmpty(String k) {
		Ll v = get(k);
		if (v == null) {
			v = new Ll();
			put(k, v);
		}
		return v;
	}
}
