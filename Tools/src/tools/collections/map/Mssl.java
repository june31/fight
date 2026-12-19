package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int64.Sl;

@SuppressWarnings("serial")
public class Mssl extends TreeMap<String, Sl> {
	public void add(String k, long v) {
		Sl s = get(k);
		if (s == null) {
			s = new Sl();
			put(k, s);
		}
		s.add(v);
	}

	public boolean remove(String k, long v) {
		Sl s = get(k);
		if (s != null) return s.remove((Long) v);
		return false;
	}

	public Sl getOrEmpty(String k) {
		Sl s = get(k);
		if (s == null) s = new Sl();
		return s;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sl getOrSetEmpty(String k) {
		Sl v = get(k);
		if (v == null) {
			v = new Sl();
			put(k, v);
		}
		return v;
	}
}
