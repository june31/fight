package tools.collections.map;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnd extends LinkedHashMap<Node, Double> {
	public Mnd() {}
	public Mnd(Map<Node, Double> m) { super(m); }

	public static Mnd of(Object... vals) {
		Mnd m = new Mnd();
		for (int i = 0; i < vals.length; i += 2) m.put((Node) vals[i], ((Number) vals[i + 1]).doubleValue());
		return m;
	}

	public double getOrZero(Node k) {
		Double v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(Node k, double v) { put(k, getOrZero(k) + v); }

	// Entries with the highest value.
	public List<Map.Entry<Node, Double>> max() {
		List<Map.Entry<Node, Double>> l = new ArrayList<>();
		for (Map.Entry<Node, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Node, Double>> min() {
		List<Map.Entry<Node, Double>> l = new ArrayList<>();
		for (Map.Entry<Node, Double> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
