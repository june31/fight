package tools.collections.map;

import java.util.TreeMap;

import tools.collections.pos.Lp;
import tools.tuple.Pos;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Molp<T> extends TreeMap<T, Lp> {
	public void add(T k, Pos v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, Pos v) {
		Lp c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lp getOrEmpty(T k) {
		Lp c = get(k);
		return c == null ? new Lp() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lp getOrSetEmpty(T k) {
		Lp c = get(k);
		if (c == null) {
			c = new Lp();
			put(k, c);
		}
		return c;
	}
}
