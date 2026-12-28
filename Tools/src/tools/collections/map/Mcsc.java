package tools.collections.map;

import java.util.TreeMap;

import tools.collections.character.Sc;

@SuppressWarnings("serial")
public class Mcsc extends TreeMap<Character, Sc> {
	public void add(char k, char v) { getOrSetEmpty(k).add(v); }

	public boolean remove(char k, char v) {
		Sc c = get(k);
		return c != null && c.remove((Character) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sc getOrEmpty(char k) {
		Sc c = get(k);
		return c == null ? new Sc() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sc getOrSetEmpty(char k) {
		Sc c = get(k);
		if (c == null) {
			c = new Sc();
			put(k, c);
		}
		return c;
	}
}
