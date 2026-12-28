package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.float64.Sd;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnsd extends LinkedHashMap<Node, Sd> {
	public void add(Node k, double v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, double v) {
		Sd c = get(k);
		return c != null && c.remove((Double) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sd getOrEmpty(Node k) {
		Sd c = get(k);
		return c == null ? new Sd() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sd getOrSetEmpty(Node k) {
		Sd c = get(k);
		if (c == null) {
			c = new Sd();
			put(k, c);
		}
		return c;
	}
}
