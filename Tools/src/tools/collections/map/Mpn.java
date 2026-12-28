package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.structures.graph.node.Node;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpn extends TreeMap<Pos, Node> {
	public Mpn() {}
	public Mpn(Map<Pos, Node> m) { super(m); }

	public static Mpn of(Object... vals) {
		Mpn m = new Mpn();
		for (int i = 0; i < vals.length; i += 2) m.put((Pos) vals[i], (Node) vals[i + 1]);
		return m;
	}

	public Node get(int l, int c) { return get(new Pos(l, c)); }

	public Node put(int l, int c, Node v) { return put(new Pos(l, c), v); }
}
