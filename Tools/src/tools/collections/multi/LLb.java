package tools.collections.multi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.bool.Lb;

@SuppressWarnings("serial")
public class LLb extends ArrayList<Lb> {
	public LLb() {}
	public LLb(Iterable<Lb> it) { for (Lb e: it) add(e); }

	public static LLb of(Lb... t) {
		LLb l = new LLb();
		for (Lb e: t) l.add(e);
		return l;
	}

	public Lb g(int i) { return get(Math.floorMod(i, size())); }

	public Lb first() { return get(0); }

	public Lb last() { return get(size() - 1); }

	public LLb filtered(Predicate<Lb> f) {
		LLb l = new LLb();
		for (Lb e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LLb mapped(Function<Lb, Lb> f) {
		LLb l = new LLb();
		for (Lb e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Lb> c) {
		for (Lb e: this) c.accept(e);
	}

	public LLb distinct() { return new LLb(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LLb copy() {
		LLb l = new LLb();
		for (Lb e: this) l.add(new Lb(e));
		return l;
	}
}
