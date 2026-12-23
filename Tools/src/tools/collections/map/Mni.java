package tools.collections.map;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mni extends LinkedHashMap<Node, Integer> {
	public Mni() {}
	public Mni(Map<Node, Integer> m) { super(m); }
	// Counts the elements.
	public Mni(Collection<Node> c) { for (Node e: c) inc(e); }

	public static Mni of(Object... vals) {
		Mni m = new Mni();
		for (int i = 0; i < vals.length; i += 2) m.put((Node) vals[i], (Integer) vals[i + 1]);
		return m;
	}

	public int getOrZero(Node k) {
		Integer v = get(k);
		return v == null ? 0 : v;
	}

	// Adds v to the value of k (0 if absent).
	public void add(Node k, int v) { put(k, getOrZero(k) + v); }

	public void inc(Node k) { add(k, 1); }

	public void dec(Node k) { add(k, -1); }

	// Entries with the highest value.
	public List<Map.Entry<Node, Integer>> max() {
		List<Map.Entry<Node, Integer>> l = new ArrayList<>();
		for (Map.Entry<Node, Integer> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) > 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}

	// Entries with the lowest value.
	public List<Map.Entry<Node, Integer>> min() {
		List<Map.Entry<Node, Integer>> l = new ArrayList<>();
		for (Map.Entry<Node, Integer> e: entrySet()) {
			if (!l.isEmpty() && e.getValue().compareTo(l.get(0).getValue()) < 0) l.clear();
			if (l.isEmpty() || e.getValue().equals(l.get(0).getValue())) l.add(e);
		}
		return l;
	}
}
