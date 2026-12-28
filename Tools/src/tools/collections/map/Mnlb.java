package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.bool.Lb;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnlb extends LinkedHashMap<Node, Lb> {
	public void add(Node k, boolean v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, boolean v) {
		Lb c = get(k);
		return c != null && c.remove((Boolean) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lb getOrEmpty(Node k) {
		Lb c = get(k);
		return c == null ? new Lb() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lb getOrSetEmpty(Node k) {
		Lb c = get(k);
		if (c == null) {
			c = new Lb();
			put(k, c);
		}
		return c;
	}
}
