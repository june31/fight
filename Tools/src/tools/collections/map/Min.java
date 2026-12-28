package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Min extends TreeMap<Integer, Node> {
	public Min() {}
	public Min(Map<Integer, Node> m) { super(m); }

	public static Min of(Object... vals) {
		Min m = new Min();
		for (int i = 0; i < vals.length; i += 2) m.put((Integer) vals[i], (Node) vals[i + 1]);
		return m;
	}
}
