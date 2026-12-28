package tools.collections.multi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.tuple.IIL;

@SuppressWarnings("serial")
public class Liil extends ArrayList<IIL> {
	public Liil() {}
	public Liil(Iterable<IIL> it) { for (IIL e: it) add(e); }
	public Liil(IIL[] t) { for (IIL e: t) add(e); }

	public static Liil of(IIL... t) { return new Liil(t); }

	public Liil sortedUp123() {
		Liil l = copy();
		l.sort(Comparator.comparingInt((IIL e) -> e.line).thenComparingInt(e -> e.col).thenComparingLong(e -> e.value));
		return l;
	}

	public Liil sortedUp312() {
		Liil l = copy();
		l.sort(Comparator.comparingLong((IIL e) -> e.value).thenComparingInt(e -> e.line).thenComparingInt(e -> e.col));
		return l;
	}

	public Liil sortedDown123() {
		Liil l = copy();
		l.sort(Comparator.comparingInt((IIL e) -> e.line).thenComparingInt(e -> e.col).thenComparingLong(e -> e.value).reversed());
		return l;
	}

	public Liil sortedDown312() {
		Liil l = copy();
		l.sort(Comparator.comparingLong((IIL e) -> e.value).thenComparingInt(e -> e.line).thenComparingInt(e -> e.col).reversed());
		return l;
	}

	public IIL g(int i) { return get(Math.floorMod(i, size())); }

	public IIL first() { return get(0); }

	public IIL last() { return get(size() - 1); }

	public Liil filtered(Predicate<IIL> f) {
		Liil l = new Liil();
		for (IIL e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public Liil mapped(Function<IIL, IIL> f) {
		Liil l = new Liil();
		for (IIL e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<IIL> c) {
		for (IIL e: this) c.accept(e);
	}

	public int count(Predicate<IIL> p) {
		int n = 0;
		for (IIL e: this) if (p.test(e)) n++;
		return n;
	}

	public Liil subbed(int s, int e) { return subbed(s, e, 1); }
	// Negative indexes count from the end. A negative step goes from e - 1 down to s.
	public Liil subbed(int s, int e, int k) {
		Liil l = new Liil();
		while (s < 0 && !isEmpty()) s += size();
		while (e < 0 && !isEmpty()) e += size();
		if (k > 0) for (int i = s; i < e; i += k) l.add(get(i));
		else for (int i = e - 1; i >= s; i += k) l.add(get(i));
		return l;
	}

	public Liil subbedFrom(int s) { return subbed(s, size(), 1); }

	public Liil subbedTo(int e) { return subbed(0, e, 1); }

	public Liil reversed() {
		Liil l = new Liil();
		for (int i = size() - 1; i >= 0; i--) l.add(get(i));
		return l;
	}

	public Liil shuffled() {
		Liil l = copy();
		Collections.shuffle(l);
		return l;
	}

	public Liil distinct() { return new Liil(new LinkedHashSet<>(this)); }

	public Liil copy() { return new Liil(this); }

	public IIL[] array() { return toArray(new IIL[0]); }

	public String join() { return join(", "); }
	public String join(String sep) {
		StringBuilder sb = new StringBuilder();
		for (IIL e: this) {
			if (sb.length() > 0) sb.append(sep);
			sb.append(e);
		}
		return sb.toString();
	}

	public void debug() { System.err.println(this); }

	public void printLn() { System.out.println(join()); }
	public void printLn(String sep) { System.out.println(join(sep)); }
}
