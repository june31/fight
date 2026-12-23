package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.bool.Lb;
import tools.collections.multi.LLb;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SLb extends LinkedHashSet<Lb> {
	public SLb() {}
	public SLb(Iterable<Lb> it) { for (Lb e: it) add(e); }

	public static SLb of(Lb... t) {
		SLb s = new SLb();
		for (Lb e: t) s.add(e);
		return s;
	}

	public LLb toList() {
		return new LLb(this);
	}
}
