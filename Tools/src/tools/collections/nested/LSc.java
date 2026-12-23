package tools.collections.nested;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.character.Sc;

@SuppressWarnings("serial")
public class LSc extends ArrayList<Sc> {
	public LSc() {}
	public LSc(Iterable<Sc> it) { for (Sc e: it) add(e); }

	public static LSc of(Sc... t) {
		LSc l = new LSc();
		for (Sc e: t) l.add(e);
		return l;
	}

	public Sc g(int i) { return get(Math.floorMod(i, size())); }

	public Sc first() { return get(0); }

	public Sc last() { return get(size() - 1); }

	public LSc filtered(Predicate<Sc> f) {
		LSc l = new LSc();
		for (Sc e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LSc mapped(Function<Sc, Sc> f) {
		LSc l = new LSc();
		for (Sc e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Sc> c) {
		for (Sc e: this) c.accept(e);
	}

	public LSc distinct() { return new LSc(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LSc copy() {
		LSc l = new LSc();
		for (Sc e: this) l.add(new Sc(e));
		return l;
	}
}
