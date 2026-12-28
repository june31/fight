package tools.collections.map;

import java.util.LinkedHashMap;

import tools.collections.object.Lo;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnlo<T> extends LinkedHashMap<Node, Lo<T>> {
	public void add(Node k, T v) { getOrSetEmpty(k).add(v); }

	public boolean remove(Node k, T v) {
		Lo<T> c = get(k);
		return c != null && c.remove(v);
	}

	// Value of k, or a new empty collection (not stored).
	public Lo<T> getOrEmpty(Node k) {
		Lo<T> c = get(k);
		return c == null ? new Lo<>() : c;
	}

	// Value of k; a new empty collection is stored if absent.
	public Lo<T> getOrSetEmpty(Node k) {
		Lo<T> c = get(k);
		if (c == null) {
			c = new Lo<>();
			put(k, c);
		}
		return c;
	}
}
