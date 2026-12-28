package tools.collections.map;

import java.util.TreeMap;

import tools.collections.object.So;

// The keys and the values must be Comparable.
@SuppressWarnings("serial")
public class Moso<A, B> extends TreeMap<A, So<B>> {
	public void add(A k, B v) { getOrSetEmpty(k).add(v); }

	// Same erasure as Map.remove(Object, Object), hence the parameter types.
	@Override
	public boolean remove(Object k, Object v) {
		So<B> c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public So<B> getOrEmpty(A k) {
		So<B> c = get(k);
		return c == null ? new So<>() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public So<B> getOrSetEmpty(A k) {
		So<B> c = get(k);
		if (c == null) {
			c = new So<>();
			put(k, c);
		}
		return c;
	}
}
