package tools.collections.map;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mll extends TreeMap<Long, Long> {
	public Mll() {}
	public Mll(Map<Long, Long> m) { super(m); }
	
	public static Mll of(Object... vals) {
		Mll m = new Mll();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((Long) vals[i], (Long) vals[i + 1]);
		}
		return m;
	}

	public long getOrZero(long k) {
		Long v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(long k, long v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<Long, Long>> max() {
		List<Map.Entry<Long, Long>> l = new ArrayList<>();
		for (Map.Entry<Long, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Long, Long>> min() {
		List<Map.Entry<Long, Long>> l = new ArrayList<>();
		for (Map.Entry<Long, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	public void inc(long k) { add(k, 1); }

	public void dec(long k) { add(k, -1); }
}
