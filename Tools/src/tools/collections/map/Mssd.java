package tools.collections.map;

import java.util.TreeMap;

import tools.collections.float64.Sd;

@SuppressWarnings("serial")
public class Mssd extends TreeMap<String, Sd> {
	public void add(String k, double v) {
		Sd s = get(k);
		if (s == null) {
			s = new Sd();
			put(k, s);
		}
		s.add(v);
	}

	public boolean remove(String k, double v) {
		Sd s = get(k);
		if (s != null) return s.remove((Double) v);
		return false;
	}

	public Sd getOrEmpty(String k) {
		Sd s = get(k);
		if (s == null) s = new Sd();
		return s;
	}
}
