package tools.collections.map;

import java.util.TreeMap;

import tools.collections.float64.Ld;

@SuppressWarnings("serial")
public class Msld extends TreeMap<String, Ld> {
	public void add(String k, double v) {
		Ld l = get(k);
		if (l == null) {
			l = new Ld();
			put(k, l);
		}
		l.add(v);
	}

	public boolean remove(String k, double v) {
		Ld l = get(k);
		if (l != null) return l.remove((Double) v);
		return false;
	}

	public Ld getOrEmpty(String k) {
		Ld l = get(k);
		if (l == null) l = new Ld();
		return l;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ld getOrSetEmpty(String k) {
		Ld v = get(k);
		if (v == null) {
			v = new Ld();
			put(k, v);
		}
		return v;
	}
}
