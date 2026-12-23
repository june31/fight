package tools.collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpd extends TreeMap<Pos, Double> {
	public Mpd() {}
	public Mpd(Map<Pos, Double> m) { super(m); }

	public static Mpd of(Object... vals) {
		Mpd m = new Mpd();
		for (int i = 0; i < vals.length; i += 2) m.put((Pos) vals[i], ((Number) vals[i + 1]).doubleValue());
		return m;
	}

	public Double get(int l, int c) { return get(new Pos(l, c)); }

	public Double put(int l, int c, double v) { return put(new Pos(l, c), v); }

	public double getOrZero(Pos k) {
		Double v = get(k);
		return v == null ? 0 : v;
	}

	public double getOrZero(int l, int c) { return getOrZero(new Pos(l, c)); }

	// Adds v to the value of k (0 if absent).
	public void add(Pos k, double v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<Pos, Double>> max() {
		List<Map.Entry<Pos, Double>> l = new ArrayList<>();
		for (Map.Entry<Pos, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Pos, Double>> min() {
		List<Map.Entry<Pos, Double>> l = new ArrayList<>();
		for (Map.Entry<Pos, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
