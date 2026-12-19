package tools.collections.map;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mld extends TreeMap<Long, Double> {
	public Mld() {}
	public Mld(Map<Long, Double> m) { super(m); }
	
	public static Mld of(Object... vals) {
		Mld m = new Mld();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((Long) vals[i], (Double) vals[i + 1]);
		}
		return m;
	}

	public double getOrZero(long k) {
		Double v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(long k, double v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<Long, Double>> max() {
		List<Map.Entry<Long, Double>> l = new ArrayList<>();
		for (Map.Entry<Long, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Long, Double>> min() {
		List<Map.Entry<Long, Double>> l = new ArrayList<>();
		for (Map.Entry<Long, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
