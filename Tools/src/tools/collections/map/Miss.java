package tools.collections.map;

import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

@SuppressWarnings("serial")
public class Miss extends TreeMap<Integer, TreeSet<String>> {
	public void add(int k, String v) {
		TreeSet<String> s = get(k);
		if (s == null) {
			s = new TreeSet<String>();
			put(k, s);
		}
		s.add(v);
	}

	public boolean remove(int k, String v) {
		Set<String> s = get(k);
		if (s != null) return s.remove(v);
		return false;
	}

	// Value of k, or a new empty collection (not stored).
	public TreeSet<String> getOrEmpty(int k) {
		TreeSet<String> v = get(k);
		return v == null ? new TreeSet<>() : v;
	}

	// Value of k; a new empty collection is stored if absent.
	public TreeSet<String> getOrSetEmpty(int k) {
		TreeSet<String> v = get(k);
		if (v == null) {
			v = new TreeSet<>();
			put(k, v);
		}
		return v;
	}
}
