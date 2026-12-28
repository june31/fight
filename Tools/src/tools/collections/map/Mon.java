package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.structures.graph.node.Node;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Mon<T> extends TreeMap<T, Node> {
	public Mon() {}
	public Mon(Map<T, Node> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mon<T> of(Object... vals) {
		Mon<T> m = new Mon<>();
		for (int i = 0; i < vals.length; i += 2) m.put((T) vals[i], (Node) vals[i + 1]);
		return m;
	}
}
