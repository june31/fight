package tools.collections.nested;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.int64.Sl;

@SuppressWarnings("serial")
public class LSl extends ArrayList<Sl> {
	public LSl() {}
	public LSl(Iterable<Sl> it) { for (Sl e: it) add(e); }

	public static LSl of(Sl... t) {
		LSl l = new LSl();
		for (Sl e: t) l.add(e);
		return l;
	}

	public Sl g(int i) { return get(Math.floorMod(i, size())); }

	public Sl first() { return get(0); }

	public Sl last() { return get(size() - 1); }

	public LSl filtered(Predicate<Sl> f) {
		LSl l = new LSl();
		for (Sl e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LSl mapped(Function<Sl, Sl> f) {
		LSl l = new LSl();
		for (Sl e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Sl> c) {
		for (Sl e: this) c.accept(e);
	}

	public LSl distinct() { return new LSl(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LSl copy() {
		LSl l = new LSl();
		for (Sl e: this) l.add(new Sl(e));
		return l;
	}
}
