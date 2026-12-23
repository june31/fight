package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.character.Sc;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SSc extends LinkedHashSet<Sc> {
	public SSc() {}
	public SSc(Iterable<Sc> it) { for (Sc e: it) add(e); }

	public static SSc of(Sc... t) {
		SSc s = new SSc();
		for (Sc e: t) s.add(e);
		return s;
	}

	public LSc toList() {
		return new LSc(this);
	}
}
