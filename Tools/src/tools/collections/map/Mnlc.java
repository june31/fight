package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.character.Lc;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnlc extends LinkedHashMap<Node, Lc> {
	public void add(Node k, char v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, char v) {
		Lc c = get(k);
		return c != null && c.remove((Character) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lc getOrEmpty(Node k) {
		Lc c = get(k);
		return c == null ? new Lc() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lc getOrSetEmpty(Node k) {
		Lc c = get(k);
		if (c == null) {
			c = new Lc();
			put(k, c);
		}
		return c;
	}
}
