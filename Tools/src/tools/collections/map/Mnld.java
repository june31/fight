package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.float64.Ld;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnld extends LinkedHashMap<Node, Ld> {
	public void add(Node k, double v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, double v) {
		Ld c = get(k);
		return c != null && c.remove((Double) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ld getOrEmpty(Node k) {
		Ld c = get(k);
		return c == null ? new Ld() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ld getOrSetEmpty(Node k) {
		Ld c = get(k);
		if (c == null) {
			c = new Ld();
			put(k, c);
		}
		return c;
	}
}
