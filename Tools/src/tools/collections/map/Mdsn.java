package tools.collections.map;

import java.util.TreeMap;

import tools.collections.node.Sn;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mdsn extends TreeMap<Double, Sn> {
	public void add(double k, Node v) { getOrSetEmpty(k).add(v); }

	public boolean remove(double k, Node v) {
		Sn c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Sn getOrEmpty(double k) {
		Sn c = get(k);
		return c == null ? new Sn() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Sn getOrSetEmpty(double k) {
		Sn c = get(k);
		if (c == null) {
			c = new Sn();
			put(k, c);
		}
		return c;
	}
}
