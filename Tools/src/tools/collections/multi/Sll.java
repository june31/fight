package tools.collections.multi;

import java.util.TreeSet;
import tools.tuple.LL;

@SuppressWarnings("serial")
public class Sll extends TreeSet<LL> {
	public Sll() { super(); }
	public Sll(Iterable<LL> it) {
		this();
		for (LL e : it) add(e);
	}

	public static Sll of(LL... t) {
		Sll s = new Sll();
		for (LL e : t) s.add(e);
		return s;
	}

	public Lll toList() {
		Lll l = new Lll();
		for (LL e : this) l.add(e);
		return l;
	}
}
