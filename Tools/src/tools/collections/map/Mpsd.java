package tools.collections.map;

import java.util.TreeMap;

import tools.collections.float64.Sd;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpsd extends TreeMap<Pos, Sd> {
	public void add(Pos k, double v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Pos k, double v) {
		Sd c = get(k);
		return c != null && c.remove((Double) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sd getOrEmpty(Pos k) {
		Sd c = get(k);
		return c == null ? new Sd() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sd getOrSetEmpty(Pos k) {
		Sd c = get(k);
		if (c == null) {
			c = new Sd();
			put(k, c);
		}
		return c;
	}
}
