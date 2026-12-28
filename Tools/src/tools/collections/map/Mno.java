package tools.collections.map;

import java.util.LinkedHashMap;
import java.util.Map;

import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Mno<T> extends LinkedHashMap<Node, T> {
	public Mno() {}
	public Mno(Map<Node, T> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <T> Mno<T> of(Object... vals) {
		Mno<T> m = new Mno<>();
		for (int i = 0; i < vals.length; i += 2) m.put((Node) vals[i], (T) vals[i + 1]);
		return m;
	}
}
