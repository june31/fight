package tools.collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mcd extends TreeMap<Character, Double> {
	public Mcd() {}
	public Mcd(Map<Character, Double> m) { super(m); }

	public static Mcd of(Object... vals) {
		Mcd m = new Mcd();
		for (int i = 0; i < vals.length; i += 2) m.put((Character) vals[i], ((Number) vals[i + 1]).doubleValue());
		return m;
	}

	public double getOrZero(char k) {
		Double v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(char k, double v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<Character, Double>> max() {
		List<Map.Entry<Character, Double>> l = new ArrayList<>();
		for (Map.Entry<Character, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Character, Double>> min() {
		List<Map.Entry<Character, Double>> l = new ArrayList<>();
		for (Map.Entry<Character, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
