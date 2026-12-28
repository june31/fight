package tools.collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mdl extends TreeMap<Double, Long> {
	public Mdl() {}
	public Mdl(Map<Double, Long> m) { super(m); }

	public static Mdl of(Object... vals) {
		Mdl m = new Mdl();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).doubleValue(), ((Number) vals[i + 1]).longValue());
		return m;
	}

	public long getOrZero(double k) {
		Long v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(double k, long v) { put(k, getOrZero(k) + v); }

	public void inc(double k) { add(k, 1); }

	public void dec(double k) { add(k, -1); }

	// Entries with the highest value.
	public List<Map.Entry<Double, Long>> max() {
		List<Map.Entry<Double, Long>> l = new ArrayList<>();
		for (Map.Entry<Double, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Double, Long>> min() {
		List<Map.Entry<Double, Long>> l = new ArrayList<>();
		for (Map.Entry<Double, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
