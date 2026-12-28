package tools.collections.map;

import java.util.TreeMap;

import tools.collections.float64.Ld;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpld extends TreeMap<Pos, Ld> {
	public void add(Pos k, double v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Pos k, double v) {
		Ld c = get(k);
		return c != null && c.remove((Double) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ld getOrEmpty(Pos k) {
		Ld c = get(k);
		return c == null ? new Ld() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ld getOrSetEmpty(Pos k) {
		Ld c = get(k);
		if (c == null) {
			c = new Ld();
			put(k, c);
		}
		return c;
	}
}
