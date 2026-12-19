package tools.collections.map;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Msl extends TreeMap<String, Long> {
	public Msl() {}
	public Msl(Map<String, Long> m) { super(m); }
	public Msl(Collection<String> c) { for (String s: c) inc(s); }

	public static Msl of(Object... vals) {
		Msl m = new Msl();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((String) vals[i], ((Number) vals[i + 1]).longValue());
		}
		return m;
	}

	public void inc(String s) { inc(s, 1); }
	public void inc(String s, long v) { put(s, getOrZero(s) + v); }
	public void dec(String s) { inc(s, -1); }
	public void dec(String s, long v) { inc(s, -v); }

	public long getOrZero(String s) {
		Long n = get(s);
		return n == null ? 0 : n;
	}

	public List<Map.Entry<String, Long>> max() {
		List<Map.Entry<String, Long>> l = new ArrayList<>();
		long max = Long.MIN_VALUE;
		for (long v: values()) if (v > max) max = v;
		for (Map.Entry<String, Long> e: entrySet()) if (e.getValue() == max) l.add(e);
		return l;
	}

	public List<Map.Entry<String, Long>> min() {
		List<Map.Entry<String, Long>> l = new ArrayList<>();
		long min = Long.MAX_VALUE;
		for (long v: values()) if (v < min) min = v;
		for (Map.Entry<String, Long> e: entrySet()) if (e.getValue() == min) l.add(e);
		return l;
	}

	// Adds v to the value of k (0 if absent).
	public void add(String k, long v) { put(k, getOrZero(k) + v); }


}
