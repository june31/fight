package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.pos.Sp;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SSp extends LinkedHashSet<Sp> {
	public SSp() {}
	public SSp(Iterable<Sp> it) { for (Sp e: it) add(e); }

	public static SSp of(Sp... t) {
		SSp s = new SSp();
		for (Sp e: t) s.add(e);
		return s;
	}

	public LSp toList() {
		return new LSp(this);
	}
}
