package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.LS;

@SuppressWarnings("serial")
public class Sls extends TreeSet<LS> {
	public Sls() { super(Comparator.comparingLong((LS e) -> e.l).thenComparing(e -> e.s)); }
	public Sls(Iterable<LS> it) {
		this();
		for (LS e: it) add(e);
	}

	public static Sls of(LS... t) {
		Sls s = new Sls();
		for (LS e: t) s.add(e);
		return s;
	}

	public Lls toList() {
		Lls l = new Lls();
		for (LS e: this) l.add(e);
		return l;
	}
}
