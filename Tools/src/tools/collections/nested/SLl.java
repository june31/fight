package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.int64.Ll;
import tools.collections.multi.int64.LLl;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SLl extends LinkedHashSet<Ll> {
	public SLl() {}
	public SLl(Iterable<Ll> it) { for (Ll e: it) add(e); }

	public static SLl of(Ll... t) {
		SLl s = new SLl();
		for (Ll e: t) s.add(e);
		return s;
	}

	public LLl toList() {
		return new LLl(this);
	}
}
