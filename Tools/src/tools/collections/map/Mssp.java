package tools.collections.map;

import java.util.TreeMap;

import tools.collections.pos.Sp;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mssp extends TreeMap<String, Sp> {
	public void add(String k, Pos v) { getOrSetEmpty(k).add(v); }

	public boolean remove(String k, Pos v) {
		Sp c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sp getOrEmpty(String k) {
		Sp c = get(k);
		return c == null ? new Sp() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sp getOrSetEmpty(String k) {
		Sp c = get(k);
		if (c == null) {
			c = new Sp();
			put(k, c);
		}
		return c;
	}
}
