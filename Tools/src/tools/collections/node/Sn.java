package tools.collections.node;

import java.util.LinkedHashSet;
import tools.structures.graph.node.Node;

@SuppressWarnings("serial")
public class Sn extends LinkedHashSet<Node> {
	public Sn() { super(); }
	public Sn(Iterable<Node> it) {
		this();
		for (Node e : it) add(e);
	}

	public static Sn of(Node... t) {
		Sn s = new Sn();
		for (Node e : t) s.add(e);
		return s;
	}

	public Ln toList() {
		Ln l = new Ln();
		for (Node e : this) l.add(e);
		return l;
	}
}
