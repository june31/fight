package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Msn extends TreeMap<String, Node> {
	public Msn() {}
	public Msn(Map<String, Node> m) { super(m); }

	public static Msn of(Object... vals) {
		Msn m = new Msn();
		for (int i = 0; i < vals.length; i += 2) m.put((String) vals[i], (Node) vals[i + 1]);
		return m;
	}
}
