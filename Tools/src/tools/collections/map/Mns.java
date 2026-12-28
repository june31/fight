package tools.collections.map;

import java.util.LinkedHashMap;
import java.util.Map;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mns extends LinkedHashMap<Node, String> {
	public Mns() {}
	public Mns(Map<Node, String> m) { super(m); }

	public static Mns of(Object... vals) {
		Mns m = new Mns();
		for (int i = 0; i < vals.length; i += 2) m.put((Node) vals[i], (String) vals[i + 1]);
		return m;
	}

	public String getOrEmpty(Node k) {
		String s = get(k);
		return s == null ? "" : s;
	}
}
