package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.IO;

// The objects must be Comparable.
@SuppressWarnings("serial")
public class Sio<T> extends TreeSet<IO<T>> {
	@SuppressWarnings("unchecked")
	public Sio() { super(Comparator.comparingInt((IO<T> e) -> e.i).thenComparing(e -> (Comparable<Object>) e.o)); }
	public Sio(Iterable<IO<T>> it) {
		this();
		for (IO<T> e: it) add(e);
	}

	@SafeVarargs
	public static <T> Sio<T> of(IO<T>... t) {
		Sio<T> s = new Sio<>();
		for (IO<T> e: t) s.add(e);
		return s;
	}

	public Lio<T> toList() {
		Lio<T> l = new Lio<>();
		for (IO<T> e: this) l.add(e);
		return l;
	}
}
