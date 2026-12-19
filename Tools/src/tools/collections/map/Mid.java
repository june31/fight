package tools.collections.map;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mid extends TreeMap<Integer, Double> {
	public Mid() {}
	public Mid(Map<Integer, Double> m) { super(m); }
	
	public static Mid of(Object... vals) {
		Mid m = new Mid();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((Integer) vals[i], (Double) vals[i + 1]);
		}
		return m;
	}

	public double getOrZero(int k) {
		Double v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(int k, double v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<Integer, Double>> max() {
		List<Map.Entry<Integer, Double>> l = new ArrayList<>();
		for (Map.Entry<Integer, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Integer, Double>> min() {
		List<Map.Entry<Integer, Double>> l = new ArrayList<>();
		for (Map.Entry<Integer, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
