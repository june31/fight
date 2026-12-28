package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.string.Ss;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnss extends LinkedHashMap<Node, Ss> {
	public void add(Node k, String v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, String v) {
		Ss c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ss getOrEmpty(Node k) {
		Ss c = get(k);
		return c == null ? new Ss() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ss getOrSetEmpty(Node k) {
		Ss c = get(k);
		if (c == null) {
			c = new Ss();
			put(k, c);
		}
		return c;
	}
}
