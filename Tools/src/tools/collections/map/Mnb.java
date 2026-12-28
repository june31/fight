package tools.collections.map;

import java.util.LinkedHashMap;
import java.util.Map;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mnb extends LinkedHashMap<Node, Boolean> {
	public Mnb() {}
	public Mnb(Map<Node, Boolean> m) { super(m); }

	public static Mnb of(Object... vals) {
		Mnb m = new Mnb();
		for (int i = 0; i < vals.length; i += 2) m.put((Node) vals[i], (Boolean) vals[i + 1]);
		return m;
	}

	public boolean getOrFalse(Node k) {
		Boolean v = get(k);
		return v != null && v;
	}
}
