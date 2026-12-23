package tools.collections.multi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.pos.Lp;

@SuppressWarnings("serial")
public class LLp extends ArrayList<Lp> {
	public LLp() {}
	public LLp(Iterable<Lp> it) { for (Lp e: it) add(e); }

	public static LLp of(Lp... t) {
		LLp l = new LLp();
		for (Lp e: t) l.add(e);
		return l;
	}

	public Lp g(int i) { return get(Math.floorMod(i, size())); }

	public Lp first() { return get(0); }

	public Lp last() { return get(size() - 1); }

	public LLp filtered(Predicate<Lp> f) {
		LLp l = new LLp();
		for (Lp e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LLp mapped(Function<Lp, Lp> f) {
		LLp l = new LLp();
		for (Lp e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Lp> c) {
		for (Lp e: this) c.accept(e);
	}

	public LLp distinct() { return new LLp(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LLp copy() {
		LLp l = new LLp();
		for (Lp e: this) l.add(new Lp(e));
		return l;
	}
}
