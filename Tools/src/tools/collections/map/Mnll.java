package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.int64.Ll;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnll extends LinkedHashMap<Node, Ll> {
	public void add(Node k, long v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, long v) {
		Ll c = get(k);
		return c != null && c.remove((Long) v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ll getOrEmpty(Node k) {
		Ll c = get(k);
		return c == null ? new Ll() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ll getOrSetEmpty(Node k) {
		Ll c = get(k);
		if (c == null) {
			c = new Ll();
			put(k, c);
		}
		return c;
	}
}
