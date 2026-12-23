package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.multi.LLs;
import tools.collections.string.Ls;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SLs extends LinkedHashSet<Ls> {
	public SLs() {}
	public SLs(Iterable<Ls> it) { for (Ls e: it) add(e); }

	public static SLs of(Ls... t) {
		SLs s = new SLs();
		for (Ls e: t) s.add(e);
		return s;
	}

	public LLs toList() {
		return new LLs(this);
	}
}
