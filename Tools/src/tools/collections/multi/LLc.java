package tools.collections.multi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.character.Lc;

@SuppressWarnings("serial")
public class LLc extends ArrayList<Lc> {
	public LLc() {}
	public LLc(Iterable<Lc> it) { for (Lc e: it) add(e); }

	public static LLc of(Lc... t) {
		LLc l = new LLc();
		for (Lc e: t) l.add(e);
		return l;
	}

	public Lc g(int i) { return get(Math.floorMod(i, size())); }

	public Lc first() { return get(0); }

	public Lc last() { return get(size() - 1); }

	public LLc filtered(Predicate<Lc> f) {
		LLc l = new LLc();
		for (Lc e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LLc mapped(Function<Lc, Lc> f) {
		LLc l = new LLc();
		for (Lc e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Lc> c) {
		for (Lc e: this) c.accept(e);
	}

	public LLc distinct() { return new LLc(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LLc copy() {
		LLc l = new LLc();
		for (Lc e: this) l.add(new Lc(e));
		return l;
	}
}
