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
import tools.tuple.IL;

// List of IL pairs (int index, long value).
@SuppressWarnings("serial")
public class Lil extends ArrayList<IL> {
	public Lil() {}
	public Lil(Iterable<IL> it) { for (IL e: it) add(e); }
	public Lil(IL[] t) { for (IL e: t) add(e); }

	public static Lil of(IL... t) { return new Lil(t); }

	public Lil addIL(int index, long value) {
		add(new IL(index, value));
		return this;
	}

	public L integers() {
		L l = new L();
		for (IL e: this) l.add(e.index);
		return l;
	}

	public Ll longs() {
		Ll l = new Ll();
		for (IL e: this) l.add(e.value);
		return l;
	}

	public IL[] array() { return toArray(new IL[0]); }

	// Sorted on index, then value.
	public Lil sortedUp() {
		Lil l = copy();
		l.sort(Comparator.comparingInt((IL e) -> e.index).thenComparingLong(e -> e.value));
		return l;
	}

	public Lil sortedDown() {
		Lil l = sortedUp();
		Collections.reverse(l);
		return l;
	}

	public IL g(int i) { return get(Math.floorMod(i, size())); }

	public IL first() { return get(0); }

	public IL last() { return get(size() - 1); }

	public void foreach(Consumer<IL> c) {
		for (IL e: this) c.accept(e);
	}

	public Lil filtered(Predicate<IL> f) {
		Lil l = new Lil();
		for (IL e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public Lil mapped(Function<IL, IL> f) {
		Lil l = new Lil();
		for (IL e: this) l.add(f.apply(e));
		return l;
	}

	public Lil subbed(int s, int e) { return subbed(s, e, 1); }
	// Negative indexes count from the end. A negative step goes from e - 1 down to s.
	public Lil subbed(int s, int e, int k) {
		Lil l = new Lil();
		while (s < 0 && !isEmpty()) s += size();
		while (e < 0 && !isEmpty()) e += size();
		if (k > 0) for (int i = s; i < e; i += k) l.add(get(i));
		else for (int i = e - 1; i >= s; i += k) l.add(get(i));
		return l;
	}

	public Lil subbedFrom(int s) { return subbed(s, size(), 1); }

	public Lil subbedTo(int e) { return subbed(0, e, 1); }

	public String join() { return join(", "); }
	public String join(String sep) {
		StringBuilder sb = new StringBuilder();
		for (IL e: this) {
			if (sb.length() > 0) sb.append(sep);
			sb.append(e);
		}
		return sb.toString();
	}

	public Lil reversed() {
		Lil l = new Lil();
		for (int i = size() - 1; i >= 0; i--) l.add(get(i));
		return l;
	}

	public Lil copy() {
		Lil l = new Lil();
		l.addAll(this);
		return l;
	}

	public Lil shuffled() {
		Lil l = copy();
		Collections.shuffle(l);
		return l;
	}

	public Lil distinct() {
		Lil l = new Lil();
		l.addAll(new LinkedHashSet<>(this));
		return l;
	}

	public int count(Predicate<IL> p) {
		int n = 0;
		for (IL e: this) if (p.test(e)) n++;
		return n;
	}

	public void debug() { System.err.println(this); }

	public void printLn() { System.out.println(join()); }
	public void printLn(String sep) { System.out.println(join(sep)); }

	public Lil sortedUpValue() {
		Lil l = copy();
		l.sort(Comparator.comparingLong((IL e) -> e.value));
		return l;
	}

	public Lil sortedDownValue() {
		Lil l = sortedUpValue();
		Collections.reverse(l);
		return l;
	}
}
