package tools.collections.map;

import java.util.TreeMap;

import tools.collections.object.Lo;

@SuppressWarnings("serial")
public class Mslo<A> extends TreeMap<String, Lo<A>> {
	public void add(String k, A v) {
		Lo<A> l = get(k);
		if (l == null) {
			l = new Lo<A>();
			put(k, l);
		}
		l.add(v);
	}

	public boolean remove(String k, A v) {
		Lo<A> l = get(k);
		if (l != null) return l.remove(v);
		return false;
	}
	
	public Lo<A> getOrSetEmpty(String k) {
		Lo<A> l = get(k);
		if (l == null) {
			l = new Lo<A>();
			put(k, l);
		}
		return l;
	}

	// Value of k, or a new empty collection (not stored).
	public Lo<A> getOrEmpty(String k) {
		Lo<A> v = get(k);
		return v == null ? new Lo<>() : v;
	}
}
