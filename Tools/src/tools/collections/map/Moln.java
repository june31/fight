package tools.collections.map;

import java.util.TreeMap;

import tools.collections.node.Ln;
import tools.structures.graph.node.Node;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Moln<T> extends TreeMap<T, Ln> {
	public void add(T k, Node v) { getOrSetEmpty(k).add(v); }

	public boolean remove(T k, Node v) {
		Ln c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ln getOrEmpty(T k) {
		Ln c = get(k);
		return c == null ? new Ln() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ln getOrSetEmpty(T k) {
		Ln c = get(k);
		if (c == null) {
			c = new Ln();
			put(k, c);
		}
		return c;
	}
}
