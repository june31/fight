package tools.collections.map;

import java.util.TreeMap;

import tools.collections.character.Lc;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mplc extends TreeMap<Pos, Lc> {
	public void add(Pos k, char v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Pos k, char v) {
		Lc c = get(k);
		return c != null && c.remove((Character) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lc getOrEmpty(Pos k) {
		Lc c = get(k);
		return c == null ? new Lc() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lc getOrSetEmpty(Pos k) {
		Lc c = get(k);
		if (c == null) {
			c = new Lc();
			put(k, c);
		}
		return c;
	}
}
