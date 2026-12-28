package tools.collections.map;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mdi extends TreeMap<Double, Integer> {
	public Mdi() {}
	public Mdi(Map<Double, Integer> m) { super(m); }
	// Counts the elements.
	public Mdi(Collection<Double> c) { for (Double e: c) inc(e); }

	public static Mdi of(Object... vals) {
		Mdi m = new Mdi();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).doubleValue(), (Integer) vals[i + 1]);
		return m;
	}

	public int getOrZero(double k) {
		Integer v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(double k, int v) { put(k, getOrZero(k) + v); }

	public void inc(double k) { add(k, 1); }

	public void dec(double k) { add(k, -1); }

	// Entries with the highest value.
	public List<Map.Entry<Double, Integer>> max() {
		List<Map.Entry<Double, Integer>> l = new ArrayList<>();
		for (Map.Entry<Double, Integer> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Double, Integer>> min() {
		List<Map.Entry<Double, Integer>> l = new ArrayList<>();
		for (Map.Entry<Double, Integer> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
