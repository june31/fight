package tools.collections.map;

import java.util.LinkedHashMap;
import java.util.Map;

import tools.structures.graph.node.Node;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mnp extends LinkedHashMap<Node, Pos> {
	public Mnp() {}
	public Mnp(Map<Node, Pos> m) { super(m); }

	public static Mnp of(Object... vals) {
		Mnp m = new Mnp();
		for (int i = 0; i < vals.length; i += 2) m.put((Node) vals[i], (Pos) vals[i + 1]);
		return m;
	}
}
