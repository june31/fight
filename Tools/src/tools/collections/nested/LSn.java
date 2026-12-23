package tools.collections.nested;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.node.Sn;

@SuppressWarnings("serial")
public class LSn extends ArrayList<Sn> {
	public LSn() {}
	public LSn(Iterable<Sn> it) { for (Sn e: it) add(e); }

	public static LSn of(Sn... t) {
		LSn l = new LSn();
		for (Sn e: t) l.add(e);
		return l;
	}

	public Sn g(int i) { return get(Math.floorMod(i, size())); }

	public Sn first() { return get(0); }

	public Sn last() { return get(size() - 1); }

	public LSn filtered(Predicate<Sn> f) {
		LSn l = new LSn();
		for (Sn e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LSn mapped(Function<Sn, Sn> f) {
		LSn l = new LSn();
		for (Sn e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Sn> c) {
		for (Sn e: this) c.accept(e);
	}

	public LSn distinct() { return new LSn(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LSn copy() {
		LSn l = new LSn();
		for (Sn e: this) l.add(new Sn(e));
		return l;
	}
}
