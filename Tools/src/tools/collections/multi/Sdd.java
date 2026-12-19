package tools.collections.multi;

import java.util.TreeSet;
import tools.tuple.DD;

@SuppressWarnings("serial")
public class Sdd extends TreeSet<DD> {
	public Sdd() { super(); }
	public Sdd(Iterable<DD> it) {
		this();
		for (DD e : it) add(e);
	}

	public static Sdd of(DD... t) {
		Sdd s = new Sdd();
		for (DD e : t) s.add(e);
		return s;
	}

	public Ldd toList() {
		Ldd l = new Ldd();
		for (DD e : this) l.add(e);
		return l;
	}
}
