package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.OI;

// The objects must be Comparable.
@SuppressWarnings("serial")
public class Soi<T> extends TreeSet<OI<T>> {
	@SuppressWarnings("unchecked")
	public Soi() { super(Comparator.comparing((OI<T> e) -> (Comparable<Object>) e.o).thenComparingInt(e -> e.i)); }
	public Soi(Iterable<OI<T>> it) {
		this();
		for (OI<T> e: it) add(e);
	}

	@SafeVarargs
	public static <T> Soi<T> of(OI<T>... t) {
		Soi<T> s = new Soi<>();
		for (OI<T> e: t) s.add(e);
		return s;
	}

	public Loi<T> toList() {
		Loi<T> l = new Loi<>();
		for (OI<T> e: this) l.add(e);
		return l;
	}
}
