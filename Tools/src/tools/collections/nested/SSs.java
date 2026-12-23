package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.string.Ss;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SSs extends LinkedHashSet<Ss> {
	public SSs() {}
	public SSs(Iterable<Ss> it) { for (Ss e: it) add(e); }

	public static SSs of(Ss... t) {
		SSs s = new SSs();
		for (Ss e: t) s.add(e);
		return s;
	}

	public LSs toList() {
		return new LSs(this);
	}
}
