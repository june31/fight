package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.int32.Si;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnsi extends LinkedHashMap<Node, Si> {
	public void add(Node k, int v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, int v) {
		Si c = get(k);
		return c != null && c.remove((Integer) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Si getOrEmpty(Node k) {
		Si c = get(k);
		return c == null ? new Si() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Si getOrSetEmpty(Node k) {
		Si c = get(k);
		if (c == null) {
			c = new Si();
			put(k, c);
		}
		return c;
	}
}
