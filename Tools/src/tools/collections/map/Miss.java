package tools.collections.map;

import java.util.TreeMap;

import tools.collections.string.Ss;

@SuppressWarnings("serial")
public class Miss extends TreeMap<Integer, Ss> {
	public void add(int k, String v) { getOrSetEmpty(k).add(v); }

	public boolean remove(int k, String v) {
		Ss c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ss getOrEmpty(int k) {
		Ss c = get(k);
		return c == null ? new Ss() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ss getOrSetEmpty(int k) {
		Ss c = get(k);
		if (c == null) {
			c = new Ss();
			put(k, c);
		}
		return c;
	}
}
