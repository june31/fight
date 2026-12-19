package tools.collections.map;

import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

@SuppressWarnings("serial")
public class Misl extends TreeMap<Integer, TreeSet<Long>> {
	public void add(int k, long v) {
		TreeSet<Long> s = get(k);
		if (s == null) {
			s = new TreeSet<Long>();
			put(k, s);
		}
		s.add(v);
	}

	public boolean remove(int k, long v) {
		Set<Long> s = get(k);
		if (s != null) return s.remove((Long) v);
		return false;
	}

	// Value of k, or a new empty collection (not stored).
	public TreeSet<Long> getOrEmpty(int k) {
		TreeSet<Long> v = get(k);
		return v == null ? new TreeSet<>() : v;
	}

	// Value of k; a new empty collection is stored if absent.
	public TreeSet<Long> getOrSetEmpty(int k) {
		TreeSet<Long> v = get(k);
		if (v == null) {
			v = new TreeSet<>();
			put(k, v);
		}
		return v;
	}
}
