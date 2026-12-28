package tools.collections.map;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnl extends LinkedHashMap<Node, Long> {
	public Mnl() {}
	public Mnl(Map<Node, Long> m) { super(m); }

	public static Mnl of(Object... vals) {
		Mnl m = new Mnl();
		for (int i = 0; i < vals.length; i += 2) m.put((Node) vals[i], ((Number) vals[i + 1]).longValue());
		return m;
	}

	public long getOrZero(Node k) {
		Long v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(Node k, long v) { put(k, getOrZero(k) + v); }

	public void inc(Node k) { add(k, 1); }

	public void dec(Node k) { add(k, -1); }

	// Entries with the highest value.
	public List<Map.Entry<Node, Long>> max() {
		List<Map.Entry<Node, Long>> l = new ArrayList<>();
		for (Map.Entry<Node, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Node, Long>> min() {
		List<Map.Entry<Node, Long>> l = new ArrayList<>();
		for (Map.Entry<Node, Long> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
