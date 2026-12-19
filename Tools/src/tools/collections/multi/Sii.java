package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;
import tools.tuple.II;

@SuppressWarnings("serial")
public class Sii extends TreeSet<II> {
	public Sii() { super(Comparator.comparingInt((II e) -> e.i).thenComparingInt(e -> e.v)); }
	public Sii(Iterable<II> it) {
		this();
		for (II e : it) add(e);
	}

	public static Sii of(II... t) {
		Sii s = new Sii();
		for (II e : t) s.add(e);
		return s;
	}

	public Lii toList() {
		Lii l = new Lii();
		for (II e : this) l.add(e);
		return l;
	}
}
