package tools.collections.multi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.float64.Ld;

@SuppressWarnings("serial")
public class LLd extends ArrayList<Ld> {
	public LLd() {}
	public LLd(Iterable<Ld> it) { for (Ld e: it) add(e); }

	public static LLd of(Ld... t) {
		LLd l = new LLd();
		for (Ld e: t) l.add(e);
		return l;
	}

	public Ld g(int i) { return get(Math.floorMod(i, size())); }

	public Ld first() { return get(0); }

	public Ld last() { return get(size() - 1); }

	public LLd filtered(Predicate<Ld> f) {
		LLd l = new LLd();
		for (Ld e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LLd mapped(Function<Ld, Ld> f) {
		LLd l = new LLd();
		for (Ld e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Ld> c) {
		for (Ld e: this) c.accept(e);
	}

	public LLd distinct() { return new LLd(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LLd copy() {
		LLd l = new LLd();
		for (Ld e: this) l.add(new Ld(e));
		return l;
	}
}
