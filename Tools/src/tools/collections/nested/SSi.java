package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.int32.Si;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SSi extends LinkedHashSet<Si> {
	public SSi() {}
	public SSi(Iterable<Si> it) { for (Si e: it) add(e); }

	public static SSi of(Si... t) {
		SSi s = new SSi();
		for (Si e: t) s.add(e);
		return s;
	}

	public LSi toList() {
		return new LSi(this);
	}
}
