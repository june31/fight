package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.int32.L;
import tools.collections.multi.LLi;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SLi extends LinkedHashSet<L> {
	public SLi() {}
	public SLi(Iterable<L> it) { for (L e: it) add(e); }

	public static SLi of(L... t) {
		SLi s = new SLi();
		for (L e: t) s.add(e);
		return s;
	}

	public LLi toList() {
		return new LLi(this);
	}
}
