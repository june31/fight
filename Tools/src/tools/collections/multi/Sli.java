package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.LI;

@SuppressWarnings("serial")
public class Sli extends TreeSet<LI> {
	public Sli() { super(Comparator.comparingLong((LI e) -> e.l).thenComparingInt(e -> e.i)); }
	public Sli(Iterable<LI> it) {
		this();
		for (LI e: it) add(e);
	}

	public static Sli of(LI... t) {
		Sli s = new Sli();
		for (LI e: t) s.add(e);
		return s;
	}

	public Lli toList() {
		Lli l = new Lli();
		for (LI e: this) l.add(e);
		return l;
	}
}
