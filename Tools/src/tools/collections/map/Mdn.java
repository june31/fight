package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mdn extends TreeMap<Double, Node> {
	public Mdn() {}
	public Mdn(Map<Double, Node> m) { super(m); }

	public static Mdn of(Object... vals) {
		Mdn m = new Mdn();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).doubleValue(), (Node) vals[i + 1]);
		return m;
	}
}
