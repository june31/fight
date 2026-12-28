package tools.collections.object;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.Collection;

@SuppressWarnings("serial")
public class Lo<T> extends ArrayList<T> {
	public Lo() {}
	public Lo(Collection<T> c) { super(c); }
	
	public T first() { return get(0); }
	public T last() { return get(size() - 1); }

	public T g(int i) { return get(Math.floorMod(i, size())); }

	public void foreach(Consumer<T> c) {
		for (T e: this) c.accept(e);
	}

	public Lo<T> filtered(Predicate<T> f) {
		Lo<T> l = new Lo<>();
		for (T e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public Lo<T> mapped(Function<T, T> f) {
		Lo<T> l = new Lo<>();
		for (T e: this) l.add(f.apply(e));
		return l;
	}

	public Lo<T> subbed(int s, int e) { return subbed(s, e, 1); }
	// Negative indexes count from the end. A negative step goes from e - 1 down to s.
	public Lo<T> subbed(int s, int e, int k) {
		Lo<T> l = new Lo<>();
		while (s < 0 && !isEmpty()) s += size();
		while (e < 0 && !isEmpty()) e += size();
		if (k > 0) for (int i = s; i < e; i += k) l.add(get(i));
		else for (int i = e - 1; i >= s; i += k) l.add(get(i));
		return l;
	}

	public Lo<T> subbed(int s) { return subbedFrom(s); }
	public Lo<T> subbedFrom(int s) { return subbed(s, size(), 1); }

	public Lo<T> subbedTo(int e) { return subbed(0, e, 1); }

	public String join() { return join(" "); }
	public String join(String sep) {
		StringBuilder sb = new StringBuilder();
		boolean w = false;
		for (T e: this) {
			if (w) sb.append(sep);
			sb.append(e);
			w = true;
		}
		return sb.toString();
	}

	public Lo<T> reversed() {
		Lo<T> l = new Lo<>();
		for (int i = size() - 1; i >= 0; i--) l.add(get(i));
		return l;
	}

	public Lo<T> copy() {
		Lo<T> l = new Lo<>();
		l.addAll(this);
		return l;
	}

	public Lo<T> shuffled() {
		Lo<T> l = copy();
		Collections.shuffle(l);
		return l;
	}

	public Lo<T> distinct() {
		Lo<T> l = new Lo<>();
		l.addAll(new LinkedHashSet<>(this));
		return l;
	}

	public int count(Predicate<T> p) {
		int n = 0;
		for (T e: this) if (p.test(e)) n++;
		return n;
	}

	public void debug() { System.err.println(this); }

	public void printLn() { System.out.println(join()); }
	public void printLn(String sep) { System.out.println(join(sep)); }

	public Lo<T> added(T x) {
		Lo<T> l = copy();
		l.add(x);
		return l;
	}

	public Lo<T> addedAll(Iterable<T> xs) {
		Lo<T> l = copy();
		for (T x: xs) l.add(x);
		return l;
	}

	@SafeVarargs
	public static <T> Lo<T> of(T... t) {
		Lo<T> l = new Lo<>();
		for (T e: t) l.add(e);
		return l;
	}
}
