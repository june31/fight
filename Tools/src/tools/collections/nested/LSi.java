package tools.collections.nested;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.int32.Si;

@SuppressWarnings("serial")
public class LSi extends ArrayList<Si> {
	public LSi() {}
	public LSi(Iterable<Si> it) { for (Si e: it) add(e); }

	public static LSi of(Si... t) {
		LSi l = new LSi();
		for (Si e: t) l.add(e);
		return l;
	}

	public Si g(int i) { return get(Math.floorMod(i, size())); }

	public Si first() { return get(0); }

	public Si last() { return get(size() - 1); }

	public LSi filtered(Predicate<Si> f) {
		LSi l = new LSi();
		for (Si e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LSi mapped(Function<Si, Si> f) {
		LSi l = new LSi();
		for (Si e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Si> c) {
		for (Si e: this) c.accept(e);
	}

	public LSi distinct() { return new LSi(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LSi copy() {
		LSi l = new LSi();
		for (Si e: this) l.add(new Si(e));
		return l;
	}
}
