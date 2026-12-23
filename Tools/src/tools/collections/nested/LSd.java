package tools.collections.nested;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.float64.Sd;

@SuppressWarnings("serial")
public class LSd extends ArrayList<Sd> {
	public LSd() {}
	public LSd(Iterable<Sd> it) { for (Sd e: it) add(e); }

	public static LSd of(Sd... t) {
		LSd l = new LSd();
		for (Sd e: t) l.add(e);
		return l;
	}

	public Sd g(int i) { return get(Math.floorMod(i, size())); }

	public Sd first() { return get(0); }

	public Sd last() { return get(size() - 1); }

	public LSd filtered(Predicate<Sd> f) {
		LSd l = new LSd();
		for (Sd e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LSd mapped(Function<Sd, Sd> f) {
		LSd l = new LSd();
		for (Sd e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Sd> c) {
		for (Sd e: this) c.accept(e);
	}

	public LSd distinct() { return new LSd(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LSd copy() {
		LSd l = new LSd();
		for (Sd e: this) l.add(new Sd(e));
		return l;
	}
}
