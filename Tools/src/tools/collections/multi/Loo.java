package tools.collections.multi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.object.Lo;
import tools.tuple.OO;

@SuppressWarnings("serial")
public class Loo<A, B> extends ArrayList<OO<A, B>> {
	public Loo() {}
	public Loo(Iterable<OO<A, B>> it) { for (OO<A, B> e: it) add(e); }
	public Loo(OO<A, B>[] t) { for (OO<A, B> e: t) add(e); }

	@SafeVarargs
	public static <A, B> Loo<A, B> of(OO<A, B>... t) {
		Loo<A, B> l = new Loo<>();
		for (OO<A, B> e: t) l.add(e);
		return l;
	}

	public Loo<A, B> addOO(A a, B b) {
		add(new OO<>(a, b));
		return this;
	}

	public Lo<A> toAList() {
		Lo<A> l = new Lo<>();
		for (OO<A, B> e: this) l.add(e.a);
		return l;
	}

	public Lo<B> toBList() {
		Lo<B> l = new Lo<>();
		for (OO<A, B> e: this) l.add(e.b);
		return l;
	}

	public OO<A, B> g(int i) { return get(Math.floorMod(i, size())); }

	public OO<A, B> first() { return get(0); }

	public OO<A, B> last() { return get(size() - 1); }

	public Loo<A, B> filtered(Predicate<OO<A, B>> f) {
		Loo<A, B> l = new Loo<>();
		for (OO<A, B> e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public Loo<A, B> mapped(Function<OO<A, B>, OO<A, B>> f) {
		Loo<A, B> l = new Loo<>();
		for (OO<A, B> e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<OO<A, B>> c) {
		for (OO<A, B> e: this) c.accept(e);
	}

	public int count(Predicate<OO<A, B>> p) {
		int n = 0;
		for (OO<A, B> e: this) if (p.test(e)) n++;
		return n;
	}

	public Loo<A, B> subbed(int s, int e) { return subbed(s, e, 1); }
	// Negative indexes count from the end. A negative step goes from e - 1 down to s.
	public Loo<A, B> subbed(int s, int e, int k) {
		Loo<A, B> l = new Loo<>();
		while (s < 0 && !isEmpty()) s += size();
		while (e < 0 && !isEmpty()) e += size();
		if (k > 0) for (int i = s; i < e; i += k) l.add(get(i));
		else for (int i = e - 1; i >= s; i += k) l.add(get(i));
		return l;
	}

	public Loo<A, B> subbedFrom(int s) { return subbed(s, size(), 1); }

	public Loo<A, B> subbedTo(int e) { return subbed(0, e, 1); }

	public Loo<A, B> reversed() {
		Loo<A, B> l = new Loo<>();
		for (int i = size() - 1; i >= 0; i--) l.add(get(i));
		return l;
	}

	public Loo<A, B> shuffled() {
		Loo<A, B> l = copy();
		Collections.shuffle(l);
		return l;
	}

	public Loo<A, B> distinct() { return new Loo<>(new LinkedHashSet<>(this)); }

	public Loo<A, B> copy() { return new Loo<>(this); }

	@SuppressWarnings({ "unchecked" })
	public OO<A, B>[] array() { return toArray(new OO[0]); }

	public String join() { return join(", "); }
	public String join(String sep) {
		StringBuilder sb = new StringBuilder();
		for (OO<A, B> e: this) {
			if (sb.length() > 0) sb.append(sep);
			sb.append(e);
		}
		return sb.toString();
	}

	public void debug() { System.err.println(this); }

	public void printLn() { System.out.println(join()); }
	public void printLn(String sep) { System.out.println(join(sep)); }
}
