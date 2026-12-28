package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.pos.Sp;
import tools.structures.graph.node.Node;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mnsp extends LinkedHashMap<Node, Sp> {
	public void add(Node k, Pos v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, Pos v) {
		Sp c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sp getOrEmpty(Node k) {
		Sp c = get(k);
		return c == null ? new Sp() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sp getOrSetEmpty(Node k) {
		Sp c = get(k);
		if (c == null) {
			c = new Sp();
			put(k, c);
		}
		return c;
	}
}
