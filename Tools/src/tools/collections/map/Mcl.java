package tools.collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mcl extends TreeMap<Character, Long> {
	public Mcl() {}
	public Mcl(Map<Character, Long> m) { super(m); }

	public static Mcl of(Object... vals) {
		Mcl m = new Mcl();
		for (int i = 0; i < vals.length; i += 2) m.put((Character) vals[i], ((Number) vals[i + 1]).longValue());
		return m;
	}

	public long getOrZero(char k) {
		Long v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(char k, long v) { put(k, getOrZero(k) + v); }

	public void inc(char k) { add(k, 1); }

	public void dec(char k) { add(k, -1); }

	// Entries with the highest value.
	public List<Map.Entry<Character, Long>> max() {
		List<Map.Entry<Character, Long>> l = new ArrayList<>();
		for (Map.Entry<Character, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Character, Long>> min() {
		List<Map.Entry<Character, Long>> l = new ArrayList<>();
		for (Map.Entry<Character, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
