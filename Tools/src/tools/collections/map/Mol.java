package tools.collections.map;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mol<T> extends TreeMap<T, Long> {
	public Mol() {}
	public Mol(Map<T, Long> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mol<T> of(Object... vals) {
		Mol<T> m = new Mol<>();
		for (int i = 0; i < vals.length; i += 2) m.put((T) vals[i], ((Number) vals[i + 1]).longValue());
		return m;
	}

	public long getOrZero(T k) {
		Long v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(T k, long v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<T, Long>> max() {
		List<Map.Entry<T, Long>> l = new ArrayList<>();
		for (Map.Entry<T, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<T, Long>> min() {
		List<Map.Entry<T, Long>> l = new ArrayList<>();
		for (Map.Entry<T, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	public void inc(T k) { add(k, 1); }

	public void dec(T k) { add(k, -1); }
}
