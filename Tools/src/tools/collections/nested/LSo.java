package tools.collections.nested;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.object.So;

@SuppressWarnings("serial")
public class LSo<T> extends ArrayList<So<T>> {
	public LSo() {}
	public LSo(Iterable<So<T>> it) { for (So<T> e: it) add(e); }

	@SafeVarargs
	public static <T> LSo<T> of(So<T>... t) {
		LSo<T> l = new LSo<>();
		for (So<T> e: t) l.add(e);
		return l;
	}

	public So<T> g(int i) { return get(Math.floorMod(i, size())); }

	public So<T> first() { return get(0); }

	public So<T> last() { return get(size() - 1); }

	public LSo<T> filtered(Predicate<So<T>> f) {
		LSo<T> l = new LSo<>();
		for (So<T> e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LSo<T> mapped(Function<So<T>, So<T>> f) {
		LSo<T> l = new LSo<>();
		for (So<T> e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<So<T>> c) {
		for (So<T> e: this) c.accept(e);
	}

	public LSo<T> distinct() { return new LSo<>(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LSo<T> copy() {
		LSo<T> l = new LSo<>();
		for (So<T> e: this) l.add(new So<>(e));
		return l;
	}
}
