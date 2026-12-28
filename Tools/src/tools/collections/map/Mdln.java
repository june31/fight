package tools.collections.map;

import java.util.TreeMap;

import tools.collections.node.Ln;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mdln extends TreeMap<Double, Ln> {
	public void add(double k, Node v) { getOrSetEmpty(k).add(v); }

	public boolean remove(double k, Node v) {
		Ln c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ln getOrEmpty(double k) {
		Ln c = get(k);
		return c == null ? new Ln() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ln getOrSetEmpty(double k) {
		Ln c = get(k);
		if (c == null) {
			c = new Ln();
			put(k, c);
		}
		return c;
	}
}
