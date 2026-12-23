package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.int64.Sl;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SSl extends LinkedHashSet<Sl> {
	public SSl() {}
	public SSl(Iterable<Sl> it) { for (Sl e: it) add(e); }

	public static SSl of(Sl... t) {
		SSl s = new SSl();
		for (Sl e: t) s.add(e);
		return s;
	}

	public LSl toList() {
		return new LSl(this);
	}
}
