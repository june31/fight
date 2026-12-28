package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.int32.L;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnli extends LinkedHashMap<Node, L> {
	public void add(Node k, int v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, int v) {
		L c = get(k);
		return c != null && c.remove((Integer) v);
	}

	// Value of k, or a new empty collection (not stored).
	public L getOrEmpty(Node k) {
		L c = get(k);
		return c == null ? new L() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public L getOrSetEmpty(Node k) {
		L c = get(k);
		if (c == null) {
			c = new L();
			put(k, c);
		}
		return c;
	}
}
