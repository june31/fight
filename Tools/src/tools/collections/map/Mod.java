package tools.collections.map;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mod<T> extends TreeMap<T, Double> {
	public Mod() {}
	public Mod(Map<T, Double> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mod<T> of(Object... vals) {
		Mod<T> m = new Mod<>();
		for (int i = 0; i < vals.length; i += 2) m.put((T) vals[i], ((Number) vals[i + 1]).doubleValue());
		return m;
	}

	public double getOrZero(T k) {
		Double v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(T k, double v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<T, Double>> max() {
		List<Map.Entry<T, Double>> l = new ArrayList<>();
		for (Map.Entry<T, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<T, Double>> min() {
		List<Map.Entry<T, Double>> l = new ArrayList<>();
		for (Map.Entry<T, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
