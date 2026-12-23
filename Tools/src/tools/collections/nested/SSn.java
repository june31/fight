package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.node.Sn;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SSn extends LinkedHashSet<Sn> {
	public SSn() {}
	public SSn(Iterable<Sn> it) { for (Sn e: it) add(e); }

	public static SSn of(Sn... t) {
		SSn s = new SSn();
		for (Sn e: t) s.add(e);
		return s;
	}

	public LSn toList() {
		return new LSn(this);
	}
}
