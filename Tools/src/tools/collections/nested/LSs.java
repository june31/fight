package tools.collections.nested;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.string.Ss;

@SuppressWarnings("serial")
public class LSs extends ArrayList<Ss> {
	public LSs() {}
	public LSs(Iterable<Ss> it) { for (Ss e: it) add(e); }

	public static LSs of(Ss... t) {
		LSs l = new LSs();
		for (Ss e: t) l.add(e);
		return l;
	}

	public Ss g(int i) { return get(Math.floorMod(i, size())); }

	public Ss first() { return get(0); }

	public Ss last() { return get(size() - 1); }

	public LSs filtered(Predicate<Ss> f) {
		LSs l = new LSs();
		for (Ss e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LSs mapped(Function<Ss, Ss> f) {
		LSs l = new LSs();
		for (Ss e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Ss> c) {
		for (Ss e: this) c.accept(e);
	}

	public LSs distinct() { return new LSs(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LSs copy() {
		LSs l = new LSs();
		for (Ss e: this) l.add(new Ss(e));
		return l;
	}
}
