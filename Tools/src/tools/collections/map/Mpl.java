package tools.collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpl extends TreeMap<Pos, Long> {
	public Mpl() {}
	public Mpl(Map<Pos, Long> m) { super(m); }

	public static Mpl of(Object... vals) {
		Mpl m = new Mpl();
		for (int i = 0; i < vals.length; i += 2) m.put((Pos) vals[i], ((Number) vals[i + 1]).longValue());
		return m;
	}

	public Long get(int l, int c) { return get(new Pos(l, c)); }

	public Long put(int l, int c, long v) { return put(new Pos(l, c), v); }

	public long getOrZero(Pos k) {
		Long v = get(k);
		return v == null ? 0 : v;
	}

	public long getOrZero(int l, int c) { return getOrZero(new Pos(l, c)); }

	// Adds v to the value of k (0 if absent).
	public void add(Pos k, long v) { put(k, getOrZero(k) + v); }

	public void inc(Pos k) { add(k, 1); }

	public void dec(Pos k) { add(k, -1); }

	// Entries with the highest value.
	public List<Map.Entry<Pos, Long>> max() {
		List<Map.Entry<Pos, Long>> l = new ArrayList<>();
		for (Map.Entry<Pos, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Pos, Long>> min() {
		List<Map.Entry<Pos, Long>> l = new ArrayList<>();
		for (Map.Entry<Pos, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
