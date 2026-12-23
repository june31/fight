package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.character.Lc;
import tools.collections.multi.LLc;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SLc extends LinkedHashSet<Lc> {
	public SLc() {}
	public SLc(Iterable<Lc> it) { for (Lc e: it) add(e); }

	public static SLc of(Lc... t) {
		SLc s = new SLc();
		for (Lc e: t) s.add(e);
		return s;
	}

	public LLc toList() {
		return new LLc(this);
	}
}
