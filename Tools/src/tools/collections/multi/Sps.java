package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.PS;

@SuppressWarnings("serial")
public class Sps extends TreeSet<PS> {
	public Sps() { super(Comparator.comparing((PS e) -> e.p).thenComparing(e -> e.s)); }
	public Sps(Iterable<PS> it) {
		this();
		for (PS e: it) add(e);
	}

	public static Sps of(PS... t) {
		Sps s = new Sps();
		for (PS e: t) s.add(e);
		return s;
	}

	public Lps toList() {
		Lps l = new Lps();
		for (PS e: this) l.add(e);
		return l;
	}
}
