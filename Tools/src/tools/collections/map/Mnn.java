package tools.collections.map;

import java.util.LinkedHashMap;
import java.util.Map;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnn extends LinkedHashMap<Node, Node> {
	public Mnn() {}
	public Mnn(Map<Node, Node> m) { super(m); }

	public static Mnn of(Object... vals) {
		Mnn m = new Mnn();
		for (int i = 0; i < vals.length; i += 2) m.put((Node) vals[i], (Node) vals[i + 1]);
		return m;
	}
}
