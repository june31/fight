package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.multi.LLp;
import tools.collections.pos.Lp;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SLp extends LinkedHashSet<Lp> {
	public SLp() {}
	public SLp(Iterable<Lp> it) { for (Lp e: it) add(e); }

	public static SLp of(Lp... t) {
		SLp s = new SLp();
		for (Lp e: t) s.add(e);
		return s;
	}

	public LLp toList() {
		return new LLp(this);
	}
}
