package tools.collections.map;

import java.util.TreeMap;

import tools.collections.bool.Lb;

@SuppressWarnings("serial")
public class Mclb extends TreeMap<Character, Lb> {
	public void add(char k, boolean v) { getOrSetEmpty(k).add(v); }

	public boolean remove(char k, boolean v) {
		Lb c = get(k);
		return c != null && c.remove((Boolean) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lb getOrEmpty(char k) {
		Lb c = get(k);
		return c == null ? new Lb() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lb getOrSetEmpty(char k) {
		Lb c = get(k);
		if (c == null) {
			c = new Lb();
			put(k, c);
		}
		return c;
	}
}
