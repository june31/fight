package tools.collections.map;

import java.util.TreeMap;

import tools.collections.int32.L;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpli extends TreeMap<Pos, L> {
	public void add(Pos k, int v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Pos k, int v) {
		L c = get(k);
		return c != null && c.remove((Integer) v);
	}

	// Value of k, or a new empty collection (not stored).
	public L getOrEmpty(Pos k) {
		L c = get(k);
		return c == null ? new L() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public L getOrSetEmpty(Pos k) {
		L c = get(k);
		if (c == null) {
			c = new L();
			put(k, c);
		}
		return c;
	}
}
