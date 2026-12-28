package tools.collections.map;

import java.util.TreeMap;

import tools.collections.object.So;

// The values must be Comparable.
@SuppressWarnings("serial")
public class Mdso<T> extends TreeMap<Double, So<T>> {
	public void add(double k, T v) { getOrSetEmpty(k).add(v); }

	public boolean remove(double k, T v) {
		So<T> c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public So<T> getOrEmpty(double k) {
		So<T> c = get(k);
		return c == null ? new So<>() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public So<T> getOrSetEmpty(double k) {
		So<T> c = get(k);
		if (c == null) {
			c = new So<>();
			put(k, c);
		}
		return c;
	}
}
