package tools.collections.multi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.object.Lo;

@SuppressWarnings("serial")
public class LLo<T> extends ArrayList<Lo<T>> {
	public LLo() {}
	public LLo(Iterable<Lo<T>> it) { for (Lo<T> e: it) add(e); }

	@SafeVarargs
	public static <T> LLo<T> of(Lo<T>... t) {
		LLo<T> l = new LLo<>();
		for (Lo<T> e: t) l.add(e);
		return l;
	}

	public Lo<T> g(int i) { return get(Math.floorMod(i, size())); }

	public Lo<T> first() { return get(0); }

	public Lo<T> last() { return get(size() - 1); }

	public LLo<T> filtered(Predicate<Lo<T>> f) {
		LLo<T> l = new LLo<>();
		for (Lo<T> e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LLo<T> mapped(Function<Lo<T>, Lo<T>> f) {
		LLo<T> l = new LLo<>();
		for (Lo<T> e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Lo<T>> c) {
		for (Lo<T> e: this) c.accept(e);
	}

	public LLo<T> distinct() { return new LLo<>(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LLo<T> copy() {
		LLo<T> l = new LLo<>();
		for (Lo<T> e: this) l.add(new Lo<>(e));
		return l;
	}
}
