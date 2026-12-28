package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.pos.Lp;
import tools.structures.graph.node.Node;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mnlp extends LinkedHashMap<Node, Lp> {
	public void add(Node k, Pos v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, Pos v) {
		Lp c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lp getOrEmpty(Node k) {
		Lp c = get(k);
		return c == null ? new Lp() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lp getOrSetEmpty(Node k) {
		Lp c = get(k);
		if (c == null) {
			c = new Lp();
			put(k, c);
		}
		return c;
	}
}
