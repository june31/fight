package tools.collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Msd extends TreeMap<String, Double> {
	public Msd() {}
	public Msd(Map<String, Double> m) { super(m); }

	public static Msd of(Object... vals) {
		Msd m = new Msd();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((String) vals[i], ((Number) vals[i + 1]).doubleValue());
		}
		return m;
	}

	public void add(String s, double v) { put(s, getOrZero(s) + v); }

	public double getOrZero(String s) {
		Double d = get(s);
		return d == null ? 0 : d;
	}

	public List<Map.Entry<String, Double>> max() {
		List<Map.Entry<String, Double>> l = new ArrayList<>();
		double max = Double.NEGATIVE_INFINITY;
		for (double v: values()) if (v > max) max = v;
		for (Map.Entry<String, Double> e: entrySet()) if (e.getValue() == max) l.add(e);
		return l;
	}

	public List<Map.Entry<String, Double>> min() {
		List<Map.Entry<String, Double>> l = new ArrayList<>();
		double min = Double.POSITIVE_INFINITY;
		for (double v: values()) if (v < min) min = v;
		for (Map.Entry<String, Double> e: entrySet()) if (e.getValue() == min) l.add(e);
		return l;
	}


}
