package tools.collections.map;

import java.util.TreeMap;

import tools.collections.pos.Lp;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mslp extends TreeMap<String, Lp> {
	public void add(String k, Pos v) { getOrSetEmpty(k).add(v); }

	public boolean remove(String k, Pos v) {
		Lp c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lp getOrEmpty(String k) {
		Lp c = get(k);
		return c == null ? new Lp() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lp getOrSetEmpty(String k) {
		Lp c = get(k);
		if (c == null) {
			c = new Lp();
			put(k, c);
		}
		return c;
	}
}
