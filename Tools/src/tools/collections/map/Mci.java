package tools.collections.map;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mci extends TreeMap<Character, Integer> {
	public Mci() {}
	public Mci(Map<Character, Integer> m) { super(m); }
	// Counts the elements.
	public Mci(Collection<Character> c) { for (Character e: c) inc(e); }

	public static Mci of(Object... vals) {
		Mci m = new Mci();
		for (int i = 0; i < vals.length; i += 2) m.put((Character) vals[i], (Integer) vals[i + 1]);
		return m;
	}

	public int getOrZero(char k) {
		Integer v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(char k, int v) { put(k, getOrZero(k) + v); }

	public void inc(char k) { add(k, 1); }

	public void dec(char k) { add(k, -1); }

	// Entries with the highest value.
	public List<Map.Entry<Character, Integer>> max() {
		List<Map.Entry<Character, Integer>> l = new ArrayList<>();
		for (Map.Entry<Character, Integer> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Character, Integer>> min() {
		List<Map.Entry<Character, Integer>> l = new ArrayList<>();
		for (Map.Entry<Character, Integer> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
