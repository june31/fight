package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.ID;

@SuppressWarnings("serial")
public class Sid extends TreeSet<ID> {
	public Sid() { super(Comparator.comparingInt((ID e) -> e.index).thenComparingDouble(e -> e.value)); }
	public Sid(Iterable<ID> it) {
		this();
		for (ID e: it) add(e);
	}

	public static Sid of(ID... t) {
		Sid s = new Sid();
		for (ID e: t) s.add(e);
		return s;
	}

	public Lid toList() {
		Lid l = new Lid();
		for (ID e: this) l.add(e);
		return l;
	}
}
