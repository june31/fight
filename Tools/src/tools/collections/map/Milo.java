package tools.collections.map;

import java.util.TreeMap;

import tools.collections.object.Lo;

@SuppressWarnings("serial")
public class Milo<A> extends TreeMap<Integer, Lo<A>> {
	public void add(int k, A v) {
		Lo<A> l = get(k);
		if (l == null) {
			l = new Lo<A>();
			put(k, l);
		}
		l.add(v);
	}

	public boolean remove(int k, A v) {
		Lo<A> l = get(k);
		if (l != null) return l.remove(v);
		return false;
	}
	
	public Lo<A> getOrSetEmpty(int k) {
		Lo<A> l = get(k);
		if (l == null) {
			l = new Lo<A>();
			put(k, l);
		}
		return l;
	}

	// Value of k, or a new empty collection (not stored).
	public Lo<A> getOrEmpty(int k) {
		Lo<A> v = get(k);
		return v == null ? new Lo<>() : v;
	}
}
