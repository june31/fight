package tools.collections.multi;

import java.util.Comparator;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.ArrayList;

import tools.collections.int32.L;
import tools.collections.int64.Ll;
import tools.tuple.LI;

// List of LI pairs (long l, int i).
@SuppressWarnings("serial")
public class Lli extends ArrayList<LI> {
	public Lli() {}
	public Lli(Iterable<LI> it) { for (LI e: it) add(e); }
	public Lli(LI[] t) { for (LI e: t) add(e); }

	public static Lli of(LI... t) { return new Lli(t); }

	public Lli addLI(long l, int i) {
		add(new LI(l, i));
		return this;
	}

	public Ll longs() {
		Ll l = new Ll();
		for (LI e: this) l.add(e.l);
		return l;
	}

	public L integers() {
		L l = new L();
		for (LI e: this) l.add(e.i);
		return l;
	}

	public LI[] array() { return toArray(new LI[0]); }

	// Sorted on l, then i.
	public Lli sortedUp() {
		Lli l = copy();
		l.sort(Comparator.comparingLong((LI e) -> e.l).thenComparingInt(e -> e.i));
		return l;
	}

	public Lli sortedDown() {
		Lli l = sortedUp();
		Collections.reverse(l);
		return l;
	}

	public LI g(int i) { return get(Math.floorMod(i, size())); }

	public LI first() { return get(0); }

	public LI last() { return get(size() - 1); }

	public void foreach(Consumer<LI> c) {
		for (LI e: this) c.accept(e);
	}

	public Lli filtered(Predicate<LI> f) {
		Lli l = new Lli();
		for (LI e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public Lli mapped(Function<LI, LI> f) {
		Lli l = new Lli();
		for (LI e: this) l.add(f.apply(e));
		return l;
	}

	public Lli subbed(int s, int e) { return subbed(s, e, 1); }
	// Negative indexes count from the end. A negative step goes from e - 1 down to s.
	public Lli subbed(int s, int e, int k) {
		Lli l = new Lli();
		while (s < 0 && !isEmpty()) s += size();
		while (e < 0 && !isEmpty()) e += size();
		if (k > 0) for (int i = s; i < e; i += k) l.add(get(i));
		else for (int i = e - 1; i >= s; i += k) l.add(get(i));
		return l;
	}

	public Lli subbedFrom(int s) { return subbed(s, size(), 1); }

	public Lli subbedTo(int e) { return subbed(0, e, 1); }

	public String join() { return join(", "); }
	public String join(String sep) {
		StringBuilder sb = new StringBuilder();
		for (LI e: this) {
			if (sb.length() > 0) sb.append(sep);
			sb.append(e);
		}
		return sb.toString();
	}

	public Lli reversed() {
		Lli l = new Lli();
		for (int i = size() - 1; i >= 0; i--) l.add(get(i));
		return l;
	}

	public Lli copy() {
		Lli l = new Lli();
		l.addAll(this);
		return l;
	}

	public Lli shuffled() {
		Lli l = copy();
		Collections.shuffle(l);
		return l;
	}

	public Lli distinct() {
		Lli l = new Lli();
		l.addAll(new LinkedHashSet<>(this));
		return l;
	}

	public int count(Predicate<LI> p) {
		int n = 0;
		for (LI e: this) if (p.test(e)) n++;
		return n;
	}

	public void debug() { System.err.println(this); }

	public void printLn() { System.out.println(join()); }
	public void printLn(String sep) { System.out.println(join(sep)); }

	public Lli sortedUpValue() {
		Lli l = copy();
		l.sort(Comparator.comparingInt((LI e) -> e.i));
		return l;
	}

	public Lli sortedDownValue() {
		Lli l = sortedUpValue();
		Collections.reverse(l);
		return l;
	}
}
