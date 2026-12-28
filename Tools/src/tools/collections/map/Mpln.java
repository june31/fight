package tools.collections.map;

import java.util.TreeMap;

import tools.collections.node.Ln;
import tools.structures.graph.node.Node;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpln extends TreeMap<Pos, Ln> {
	public void add(Pos k, Node v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Pos k, Node v) {
		Ln c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Ln getOrEmpty(Pos k) {
		Ln c = get(k);
		return c == null ? new Ln() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Ln getOrSetEmpty(Pos k) {
		Ln c = get(k);
		if (c == null) {
			c = new Ln();
			put(k, c);
		}
		return c;
	}
}
