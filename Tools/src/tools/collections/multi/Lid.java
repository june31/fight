package tools.collections.multi;

import java.util.Comparator;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.ArrayList;

import tools.collections.float64.Ld;
import tools.collections.int32.L;
import tools.tuple.ID;

// List of ID pairs (int index, double value).
@SuppressWarnings("serial")
public class Lid extends ArrayList<ID> {
	public Lid() {}
	public Lid(Iterable<ID> it) { for (ID e: it) add(e); }
	public Lid(ID[] t) { for (ID e: t) add(e); }

	public static Lid of(ID... t) { return new Lid(t); }

	public Lid addID(int index, double value) {
		add(new ID(index, value));
		return this;
	}

	public L integers() {
		L l = new L();
		for (ID e: this) l.add(e.index);
		return l;
	}

	public Ld doubles() {
		Ld l = new Ld();
		for (ID e: this) l.add(e.value);
		return l;
	}

	public ID[] array() { return toArray(new ID[0]); }

	// Sorted on index, then value.
	public Lid sortedUp() {
		Lid l = copy();
		l.sort(Comparator.comparingInt((ID e) -> e.index).thenComparingDouble(e -> e.value));
		return l;
	}

	public Lid sortedDown() {
		Lid l = sortedUp();
		Collections.reverse(l);
		return l;
	}

	public ID g(int i) { return get(Math.floorMod(i, size())); }

	public ID first() { return get(0); }

	public ID last() { return get(size() - 1); }

	public void foreach(Consumer<ID> c) {
		for (ID e: this) c.accept(e);
	}

	public Lid filtered(Predicate<ID> f) {
		Lid l = new Lid();
		for (ID e: this) if (f.test(e)) l.add(e);
		return l;
	}

	public Lid mapped(Function<ID, ID> f) {
		Lid l = new Lid();
		for (ID e: this) l.add(f.apply(e));
		return l;
	}

	public Lid subbed(int s, int e) { return subbed(s, e, 1); }
	// Negative indexes count from the end. A negative step goes from e - 1 down to s.
	public Lid subbed(int s, int e, int k) {
		Lid l = new Lid();
		while (s < 0 && !isEmpty()) s += size();
		while (e < 0 && !isEmpty()) e += size();
		if (k > 0) for (int i = s; i < e; i += k) l.add(get(i));
		else for (int i = e - 1; i >= s; i += k) l.add(get(i));
		return l;
	}

	public Lid subbedFrom(int s) { return subbed(s, size(), 1); }

	public Lid subbedTo(int e) { return subbed(0, e, 1); }

	public String join() { return join(", "); }
	public String join(String sep) {
		StringBuilder sb = new StringBuilder();
		for (ID e: this) {
			if (sb.length() > 0) sb.append(sep);
			sb.append(e);
		}
		return sb.toString();
	}

	public Lid reversed() {
		Lid l = new Lid();
		for (int i = size() - 1; i >= 0; i--) l.add(get(i));
		return l;
	}

	public Lid copy() {
		Lid l = new Lid();
		l.addAll(this);
		return l;
	}

	public Lid shuffled() {
		Lid l = copy();
		Collections.shuffle(l);
		return l;
	}

	public Lid distinct() {
		Lid l = new Lid();
		l.addAll(new LinkedHashSet<>(this));
		return l;
	}

	public int count(Predicate<ID> p) {
		int n = 0;
		for (ID e: this) if (p.test(e)) n++;
		return n;
	}

	public void debug() { System.err.println(this); }

	public void printLn() { System.out.println(join()); }
	public void printLn(String sep) { System.out.println(join(sep)); }

	public Lid sortedUpValue() {
		Lid l = copy();
		l.sort(Comparator.comparingDouble((ID e) -> e.value));
		return l;
	}

	public Lid sortedDownValue() {
		Lid l = sortedUpValue();
		Collections.reverse(l);
		return l;
	}
}
