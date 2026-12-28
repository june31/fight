package tools.collections.map;

import java.util.LinkedHashMap;
import java.util.Map;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnc extends LinkedHashMap<Node, Character> {
	public Mnc() {}
	public Mnc(Map<Node, Character> m) { super(m); }

	public static Mnc of(Object... vals) {
		Mnc m = new Mnc();
		for (int i = 0; i < vals.length; i += 2) m.put((Node) vals[i], (Character) vals[i + 1]);
		return m;
	}
}
