package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.string.Ls;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnls extends LinkedHashMap<Node, Ls> {
	public void add(Node k, String v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, String v) {
		Ls c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ls getOrEmpty(Node k) {
		Ls c = get(k);
		return c == null ? new Ls() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ls getOrSetEmpty(Node k) {
		Ls c = get(k);
		if (c == null) {
			c = new Ls();
			put(k, c);
		}
		return c;
	}
}
