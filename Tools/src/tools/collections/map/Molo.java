package tools.collections.map;

import java.util.TreeMap;

import tools.collections.object.Lo;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Molo<A, B> extends TreeMap<A, Lo<B>> {
	public void add(A k, B v) { getOrSetEmpty(k).add(v); }

	// Same erasure as Map.remove(Object, Object), hence the parameter types.
	@Override
	public boolean remove(Object k, Object v) {
		Lo<B> c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lo<B> getOrEmpty(A k) {
		Lo<B> c = get(k);
		return c == null ? new Lo<>() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lo<B> getOrSetEmpty(A k) {
		Lo<B> c = get(k);
		if (c == null) {
			c = new Lo<>();
			put(k, c);
		}
		return c;
	}
}
