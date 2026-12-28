package tools.collections.map;

import java.util.TreeMap;

import tools.collections.character.Lc;

@SuppressWarnings("serial")
public class Mdlc extends TreeMap<Double, Lc> {
	public void add(double k, char v) { getOrSetEmpty(k).add(v); }

	public boolean remove(double k, char v) {
		Lc c = get(k);
		return c != null && c.remove((Character) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lc getOrEmpty(double k) {
		Lc c = get(k);
		return c == null ? new Lc() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lc getOrSetEmpty(double k) {
		Lc c = get(k);
		if (c == null) {
			c = new Lc();
			put(k, c);
		}
		return c;
	}
}
