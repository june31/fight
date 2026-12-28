package tools.collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mdd extends TreeMap<Double, Double> {
	public Mdd() {}
	public Mdd(Map<Double, Double> m) { super(m); }

	public static Mdd of(double... t) {
		Mdd m = new Mdd();
		for (int i = 0; i < t.length; i += 2) m.put(t[i], t[i + 1]);
		return m;
	}

	public double getOrZero(double k) {
		Double v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(double k, double v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<Double, Double>> max() {
		List<Map.Entry<Double, Double>> l = new ArrayList<>();
		for (Map.Entry<Double, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Double, Double>> min() {
		List<Map.Entry<Double, Double>> l = new ArrayList<>();
		for (Map.Entry<Double, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
