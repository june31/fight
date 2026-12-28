package tools.collections.map;

import java.util.TreeMap;

import tools.collections.pos.Sp;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mdsp extends TreeMap<Double, Sp> {
	public void add(double k, Pos v) { getOrSetEmpty(k).add(v); }

	public boolean remove(double k, Pos v) {
		Sp c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sp getOrEmpty(double k) {
		Sp c = get(k);
		return c == null ? new Sp() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sp getOrSetEmpty(double k) {
		Sp c = get(k);
		if (c == null) {
			c = new Sp();
			put(k, c);
		}
		return c;
	}
}
