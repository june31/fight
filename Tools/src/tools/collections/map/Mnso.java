package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.object.So;
import tools.structures.graph.node.Node;

// The values must be Comparable.
@SuppressWarnings("serial")
public class Mnso<T> extends LinkedHashMap<Node, So<T>> {
	public void add(Node k, T v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, T v) {
		So<T> c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public So<T> getOrEmpty(Node k) {
		So<T> c = get(k);
		return c == null ? new So<>() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public So<T> getOrSetEmpty(Node k) {
		So<T> c = get(k);
		if (c == null) {
			c = new So<>();
			put(k, c);
		}
		return c;
	}
}
