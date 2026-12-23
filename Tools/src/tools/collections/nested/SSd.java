package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.float64.Sd;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SSd extends LinkedHashSet<Sd> {
	public SSd() {}
	public SSd(Iterable<Sd> it) { for (Sd e: it) add(e); }

	public static SSd of(Sd... t) {
		SSd s = new SSd();
		for (Sd e: t) s.add(e);
		return s;
	}

	public LSd toList() {
		return new LSd(this);
	}
}
