package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.OO;

// The objects must be Comparable.
@SuppressWarnings("serial")
public class Soo<A, B> extends TreeSet<OO<A, B>> {
	@SuppressWarnings("unchecked")
	public Soo() { super(Comparator.comparing((OO<A, B> e) -> (Comparable<Object>) e.a).thenComparing(e -> (Comparable<Object>) e.b)); }
	public Soo(Iterable<OO<A, B>> it) {
		this();
		for (OO<A, B> e: it) add(e);
	}

	@SafeVarargs
	public static <A, B> Soo<A, B> of(OO<A, B>... t) {
		Soo<A, B> s = new Soo<>();
		for (OO<A, B> e: t) s.add(e);
		return s;
	}

	public Loo<A, B> toList() {
		Loo<A, B> l = new Loo<>();
		for (OO<A, B> e: this) l.add(e);
		return l;
	}
}
