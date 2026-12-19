package tools.collections.pos;

import java.util.TreeSet;
import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Sp extends TreeSet<Pos> {
	public Sp() { super(); }
	public Sp(Iterable<Pos> it) {
		this();
		for (Pos e : it) add(e);
	}

	public static Sp of(Pos... t) {
		Sp s = new Sp();
		for (Pos e : t) s.add(e);
		return s;
	}

	public Lp toList() {
		Lp l = new Lp();
		for (Pos e : this) l.add(e);
		return l;
	}
}
