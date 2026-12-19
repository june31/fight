package tools.collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mplp extends TreeMap<Pos, List<Pos>> {
	public void add(Pos k, Pos v) {
		List<Pos> l = get(k);
		if (l == null) {
			l = new ArrayList<Pos>();
			put(k, l);
		}
		l.add(v);
	}

	public boolean remove(Pos k, Pos v) {
		List<Pos> l = get(k);
		if (l != null) return l.remove(v);
		return false;
	}

	// Value of k, or a new empty collection (not stored).
	public List<Pos> getOrEmpty(Pos k) {
		List<Pos> v = get(k);
		return v == null ? new ArrayList<>() : v;
	}

	// Value of k; a new empty collection is stored if absent.
	public List<Pos> getOrSetEmpty(Pos k) {
		List<Pos> v = get(k);
		if (v == null) {
			v = new ArrayList<>();
			put(k, v);
		}
		return v;
	}
}
