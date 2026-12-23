package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.float64.Ld;
import tools.collections.multi.LLd;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SLd extends LinkedHashSet<Ld> {
	public SLd() {}
	public SLd(Iterable<Ld> it) { for (Ld e: it) add(e); }

	public static SLd of(Ld... t) {
		SLd s = new SLd();
		for (Ld e: t) s.add(e);
		return s;
	}

	public LLd toList() {
		return new LLd(this);
	}
}
