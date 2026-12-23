package tools.collections.nested;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.pos.Sp;

@SuppressWarnings("serial")
public class LSp extends ArrayList<Sp> {
	public LSp() {}
	public LSp(Iterable<Sp> it) { for (Sp e: it) add(e); }

	public static LSp of(Sp... t) {
		LSp l = new LSp();
		for (Sp e: t) l.add(e);
		return l;
	}

	public Sp g(int i) { return get(Math.floorMod(i, size())); }

	public Sp first() { return get(0); }

	public Sp last() { return get(size() - 1); }

	public LSp filtered(Predicate<Sp> f) {
		LSp l = new LSp();
		for (Sp e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public LSp mapped(Function<Sp, Sp> f) {
		LSp l = new LSp();
		for (Sp e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Sp> c) {
		for (Sp e: this) c.accept(e);
	}

	public LSp distinct() { return new LSp(new LinkedHashSet<>(this)); }

	// The elements are copied too.
	public LSp copy() {
		LSp l = new LSp();
		for (Sp e: this) l.add(new Sp(e));
		return l;
	}
}
