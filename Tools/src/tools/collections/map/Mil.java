package tools.collections.map;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mil extends TreeMap<Integer, Long> {
	public Mil() {}
	public Mil(Map<Integer, Long> m) { super(m); }
	
	public static Mil of(Object... vals) {
		Mil m = new Mil();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((Integer) vals[i], (Long) vals[i + 1]);
		}
		return m;
	}

	public long getOrZero(int k) {
		Long v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(int k, long v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<Integer, Long>> max() {
		List<Map.Entry<Integer, Long>> l = new ArrayList<>();
		for (Map.Entry<Integer, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Integer, Long>> min() {
		List<Map.Entry<Integer, Long>> l = new ArrayList<>();
		for (Map.Entry<Integer, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	public void inc(int k) { add(k, 1); }

	public void dec(int k) { add(k, -1); }
}
