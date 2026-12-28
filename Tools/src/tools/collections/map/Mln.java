package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mln extends TreeMap<Long, Node> {
	public Mln() {}
	public Mln(Map<Long, Node> m) { super(m); }

	public static Mln of(Object... vals) {
		Mln m = new Mln();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).longValue(), (Node) vals[i + 1]);
		return m;
	}
}
