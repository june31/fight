package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.DS;

@SuppressWarnings("serial")
public class Sds extends TreeSet<DS> {
	public Sds() { super(Comparator.comparingDouble((DS e) -> e.d).thenComparing(e -> e.s)); }
	public Sds(Iterable<DS> it) {
		this();
		for (DS e: it) add(e);
	}

	public static Sds of(DS... t) {
		Sds s = new Sds();
		for (DS e: t) s.add(e);
		return s;
	}

	public Lds toList() {
		Lds l = new Lds();
		for (DS e: this) l.add(e);
		return l;
	}
}
