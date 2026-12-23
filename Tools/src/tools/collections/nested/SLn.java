package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.multi.LLn;
import tools.collections.node.Ln;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SLn extends LinkedHashSet<Ln> {
	public SLn() {}
	public SLn(Iterable<Ln> it) { for (Ln e: it) add(e); }

	public static SLn of(Ln... t) {
		SLn s = new SLn();
		for (Ln e: t) s.add(e);
		return s;
	}

	public LLn toList() {
		return new LLn(this);
	}
}
