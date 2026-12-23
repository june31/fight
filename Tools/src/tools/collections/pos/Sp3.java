package tools.collections.pos;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.Pos3;

@SuppressWarnings("serial")
public class Sp3 extends TreeSet<Pos3> {
	public Sp3() { super(Comparator.comparingInt((Pos3 e) -> e.x).thenComparingInt(e -> e.y).thenComparingInt(e -> e.z)); }
	public Sp3(Iterable<Pos3> it) {
		this();
		for (Pos3 e: it) add(e);
	}

	public static Sp3 of(Pos3... t) {
		Sp3 s = new Sp3();
		for (Pos3 e: t) s.add(e);
		return s;
	}

	public Lp3 toList() {
		Lp3 l = new Lp3();
		for (Pos3 e: this) l.add(e);
		return l;
	}
}
