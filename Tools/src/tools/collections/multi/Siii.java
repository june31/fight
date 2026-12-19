package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;
import tools.tuple.III;

@SuppressWarnings("serial")
public class Siii extends TreeSet<III> {
	public Siii() { super(Comparator.comparingInt((III e) -> e.line).thenComparingInt(e -> e.col).thenComparingInt(e -> e.value)); }
	public Siii(Iterable<III> it) {
		this();
		for (III e : it) add(e);
	}

	public static Siii of(III... t) {
		Siii s = new Siii();
		for (III e : t) s.add(e);
		return s;
	}

	public Liii toList() {
		Liii l = new Liii();
		for (III e : this) l.add(e);
		return l;
	}
}
