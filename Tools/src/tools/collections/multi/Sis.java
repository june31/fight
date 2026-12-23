package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.IS;

@SuppressWarnings("serial")
public class Sis extends TreeSet<IS> {
	public Sis() { super(Comparator.comparingInt((IS e) -> e.i).thenComparing(e -> e.s)); }
	public Sis(Iterable<IS> it) {
		this();
		for (IS e: it) add(e);
	}

	public static Sis of(IS... t) {
		Sis s = new Sis();
		for (IS e: t) s.add(e);
		return s;
	}

	public Lis toList() {
		Lis l = new Lis();
		for (IS e: this) l.add(e);
		return l;
	}
}
