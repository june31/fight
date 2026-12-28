package tools.collections.map;

import java.util.TreeMap;

import tools.collections.string.Ss;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpss extends TreeMap<Pos, Ss> {
	public void add(Pos k, String v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Pos k, String v) {
		Ss c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ss getOrEmpty(Pos k) {
		Ss c = get(k);
		return c == null ? new Ss() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ss getOrSetEmpty(Pos k) {
		Ss c = get(k);
		if (c == null) {
			c = new Ss();
			put(k, c);
		}
		return c;
	}
}
