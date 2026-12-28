package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mcn extends TreeMap<Character, Node> {
	public Mcn() {}
	public Mcn(Map<Character, Node> m) { super(m); }

	public static Mcn of(Object... vals) {
		Mcn m = new Mcn();
		for (int i = 0; i < vals.length; i += 2) m.put((Character) vals[i], (Node) vals[i + 1]);
		return m;
	}
}
