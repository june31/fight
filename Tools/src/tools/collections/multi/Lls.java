package tools.collections.multi;

import java.util.Comparator;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.ArrayList;

import tools.collections.int64.Ll;
import tools.collections.string.Ls;
import tools.tuple.LS;

// List of LS pairs (long l, String s).
@SuppressWarnings("serial")
public class Lls extends ArrayList<LS> {
	public Lls() {}
	public Lls(Iterable<LS> it) { for (LS e: it) add(e); }
	public Lls(LS[] t) { for (LS e: t) add(e); }

	public static Lls of(LS... t) { return new Lls(t); }

	public Lls addLS(long l, String s) {
		add(new LS(l, s));
		return this;
	}

	public Ll longs() {
		Ll l = new Ll();
		for (LS e: this) l.add(e.l);
		return l;
	}

	public Ls strings() {
		Ls l = new Ls();
		for (LS e: this) l.add(e.s);
		return l;
	}

	public LS[] array() { return toArray(new LS[0]); }

	// Sorted on l, then s.
	public Lls sortedUp() {
		Lls l = copy();
		l.sort(Comparator.comparingLong((LS e) -> e.l).thenComparing(e -> e.s));
		return l;
	}

	public Lls sortedDown() {
		Lls l = sortedUp();
		Collections.reverse(l);
		return l;
	}

	public LS g(int i) { return get(Math.floorMod(i, size())); }

	public LS first() { return get(0); }

	public LS last() { return get(size() - 1); }

	public void foreach(Consumer<LS> c) {
		for (LS e: this) c.accept(e);
	}

	public Lls filtered(Predicate<LS> f) {
		Lls l = new Lls();
		for (LS e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public Lls mapped(Function<LS, LS> f) {
		Lls l = new Lls();
		for (LS e: this) l.add(f.apply(e));
		return l;
	}

	public Lls subbed(int s, int e) { return subbed(s, e, 1); }
	// Negative indexes count from the end. A negative step goes from e - 1 down to s.
	public Lls subbed(int s, int e, int k) {
		Lls l = new Lls();
		while (s < 0 && !isEmpty()) s += size();
		while (e < 0 && !isEmpty()) e += size();
		if (k > 0) for (int i = s; i < e; i += k) l.add(get(i));
		else for (int i = e - 1; i >= s; i += k) l.add(get(i));
		return l;
	}

	public Lls subbedFrom(int s) { return subbed(s, size(), 1); }

	public Lls subbedTo(int e) { return subbed(0, e, 1); }

	public String join() { return join(", "); }
	public String join(String sep) {
		StringBuilder sb = new StringBuilder();
		for (LS e: this) {
			if (sb.length() > 0) sb.append(sep);
			sb.append(e);
		}
		return sb.toString();
	}

	public Lls reversed() {
		Lls l = new Lls();
		for (int i = size() - 1; i >= 0; i--) l.add(get(i));
		return l;
	}

	public Lls copy() {
		Lls l = new Lls();
		l.addAll(this);
		return l;
	}

	public Lls shuffled() {
		Lls l = copy();
		Collections.shuffle(l);
		return l;
	}

	public Lls distinct() {
		Lls l = new Lls();
		l.addAll(new LinkedHashSet<>(this));
		return l;
	}

	public int count(Predicate<LS> p) {
		int n = 0;
		for (LS e: this) if (p.test(e)) n++;
		return n;
	}

	public void debug() { System.err.println(this); }

	public void printLn() { System.out.println(join()); }
	public void printLn(String sep) { System.out.println(join(sep)); }
}
