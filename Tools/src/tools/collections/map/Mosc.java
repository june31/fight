package tools.collections.map;

import java.util.TreeMap;

import tools.collections.character.Sc;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Mosc<T> extends TreeMap<T, Sc> {
	public void add(T k, char v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, char v) {
		Sc c = get(k);
		return c != null && c.remove((Character) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sc getOrEmpty(T k) {
		Sc c = get(k);
		return c == null ? new Sc() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sc getOrSetEmpty(T k) {
		Sc c = get(k);
		if (c == null) {
			c = new Sc();
			put(k, c);
		}
		return c;
	}
}
