package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.character.Sc;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnsc extends LinkedHashMap<Node, Sc> {
	public void add(Node k, char v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, char v) {
		Sc c = get(k);
		return c != null && c.remove((Character) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sc getOrEmpty(Node k) {
		Sc c = get(k);
		return c == null ? new Sc() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sc getOrSetEmpty(Node k) {
		Sc c = get(k);
		if (c == null) {
			c = new Sc();
			put(k, c);
		}
		return c;
	}
}
