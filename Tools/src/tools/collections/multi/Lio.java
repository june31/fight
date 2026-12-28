package tools.collections.multi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.int32.L;
import tools.collections.object.Lo;
import tools.tuple.IO;

@SuppressWarnings("serial")
public class Lio<T> extends ArrayList<IO<T>> {
	public Lio() {}
	public Lio(Iterable<IO<T>> it) { for (IO<T> e: it) add(e); }
	public Lio(IO<T>[] t) { for (IO<T> e: t) add(e); }

	@SafeVarargs
	public static <T> Lio<T> of(IO<T>... t) {
		Lio<T> l = new Lio<>();
		for (IO<T> e: t) l.add(e);
		return l;
	}

	public Lio<T> addIO(int i, T o) {
		add(new IO<>(i, o));
		return this;
	}

	public L integers() {
		L l = new L();
		for (IO<T> e: this) l.add(e.i);
		return l;
	}

	public Lo<T> objects() {
		Lo<T> l = new Lo<>();
		for (IO<T> e: this) l.add(e.o);
		return l;
	}

	public Lio<T> sortedUp() {
		Lio<T> l = copy();
		l.sort(Comparator.comparingInt(e -> e.i));
		return l;
	}

	public Lio<T> sortedDown() {
		Lio<T> l = copy();
		l.sort((a, b) -> Integer.compare(b.i, a.i));
		return l;
	}

	public IO<T> min() {
		IO<T> min = new IO<>(Integer.MAX_VALUE, null);
		for (IO<T> e: this) if (e.i < min.i) min = e;
		return min;
	}

	public IO<T> max() {
		IO<T> max = new IO<>(Integer.MIN_VALUE, null);
		for (IO<T> e: this) if (e.i > max.i) max = e;
		return max;
	}

	public int sum() {
		int s = 0;
		for (IO<T> e: this) s += e.i;
		return s;
	}

	public int mul() {
		int p = 1;
		for (IO<T> e: this) p *= e.i;
		return p;
	}

	public long mulLong() {
		long p = 1;
		for (IO<T> e: this) p *= e.i;
		return p;
	}

	public double mean() {
		long s = 0; // sum() may overflow
		for (var x: this) s += x.i;
		return (double) s / size();
	}

	public double median() {
		Lio<T> l = sortedUp();
		int n = size();
		if (n % 2 == 1) return l.get(n / 2).i;
		return (l.get(n / 2 - 1).i + l.get(n / 2).i) / 2d;
	}

	public IO<T> g(int i) { return get(Math.floorMod(i, size())); }

	public IO<T> first() { return get(0); }

	public IO<T> last() { return get(size() - 1); }

	public Lio<T> filtered(Predicate<IO<T>> f) {
		Lio<T> l = new Lio<>();
		for (IO<T> e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public Lio<T> mapped(Function<IO<T>, IO<T>> f) {
		Lio<T> l = new Lio<>();
		for (IO<T> e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<IO<T>> c) {
		for (IO<T> e: this) c.accept(e);
	}

	public int count(Predicate<IO<T>> p) {
		int n = 0;
		for (IO<T> e: this) if (p.test(e)) n++;
		return n;
	}

	public Lio<T> subbed(int s, int e) { return subbed(s, e, 1); }
	// Negative indexes count from the end. A negative step goes from e - 1 down to s.
	public Lio<T> subbed(int s, int e, int k) {
		Lio<T> l = new Lio<>();
		while (s < 0 && !isEmpty()) s += size();
		while (e < 0 && !isEmpty()) e += size();
		if (k > 0) for (int i = s; i < e; i += k) l.add(get(i));
		else for (int i = e - 1; i >= s; i += k) l.add(get(i));
		return l;
	}

	public Lio<T> subbedFrom(int s) { return subbed(s, size(), 1); }

	public Lio<T> subbedTo(int e) { return subbed(0, e, 1); }

	public Lio<T> reversed() {
		Lio<T> l = new Lio<>();
		for (int i = size() - 1; i >= 0; i--) l.add(get(i));
		return l;
	}

	public Lio<T> shuffled() {
		Lio<T> l = copy();
		Collections.shuffle(l);
		return l;
	}

	public Lio<T> distinct() { return new Lio<>(new LinkedHashSet<>(this)); }

	public Lio<T> copy() { return new Lio<>(this); }

	@SuppressWarnings({ "unchecked" })
	public IO<T>[] array() { return toArray(new IO[0]); }

	public String join() { return join(", "); }
	public String join(String sep) {
		StringBuilder sb = new StringBuilder();
		for (IO<T> e: this) {
			if (sb.length() > 0) sb.append(sep);
			sb.append(e);
		}
		return sb.toString();
	}

	public void debug() { System.err.println(this); }

	public void printLn() { System.out.println(join()); }
	public void printLn(String sep) { System.out.println(join(sep)); }
}
