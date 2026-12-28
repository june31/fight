package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.int64.Sl;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnsl extends LinkedHashMap<Node, Sl> {
	public void add(Node k, long v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, long v) {
		Sl c = get(k);
		return c != null && c.remove((Long) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sl getOrEmpty(Node k) {
		Sl c = get(k);
		return c == null ? new Sl() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sl getOrSetEmpty(Node k) {
		Sl c = get(k);
		if (c == null) {
			c = new Sl();
			put(k, c);
		}
		return c;
	}
}
