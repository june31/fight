package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.SS;

@SuppressWarnings("serial")
public class Sss extends TreeSet<SS> {
	public Sss() { super(Comparator.comparing((SS e) -> e.a).thenComparing(e -> e.b)); }
	public Sss(Iterable<SS> it) {
		this();
		for (SS e: it) add(e);
	}

	public static Sss of(SS... t) {
		Sss s = new Sss();
		for (SS e: t) s.add(e);
		return s;
	}

	public Lss toList() {
		Lss l = new Lss();
		for (SS e: this) l.add(e);
		return l;
	}
}
