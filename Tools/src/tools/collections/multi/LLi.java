package tools.collections.multi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.int32.L;
import tools.collections.string.Ls;

@SuppressWarnings("serial")
public class LLi extends ArrayList<L> {

	public LLi() {}
	public LLi(Collection<L> c) { super(c); }
	
	public static LLi fromLs(Ls ls) {
		LLi lli = new LLi();
		for (String s: ls) lli.add(new L(s));
		return lli;
	}
	
	public static LLi fromLsChars(Ls ls) {
		LLi lli = new LLi();
		for (String s: ls) {
			L l = new L();
			for (char c: s.toCharArray()) l.add((int) c);
			lli.add(l);
		}
		return lli;
	}

	public static LLi fromLsDigits(Ls ls) {
		LLi lli = new LLi();
		for (String s: ls) {
			L l = new L();
			for (char c: s.toCharArray()) l.add(c - '0');
			lli.add(l);
		}
		return lli;
	}
	
	public LLi filtered(Predicate<L> f) {
		LLi ll = new LLi();
		for (L l: this) if (f.test(l)) ll.add(l);
		return ll;
	}
	
	public L first() {
		return get(0);
	}
	
	public L last() {
		return get(size() - 1);
	}
	
	public LLi copy() {
		LLi lli = new LLi();
		for (L l: this) lli.add(l.copy());
		return lli;
	}

	public static LLi of(L... t) {
		LLi l = new LLi();
		for (L e: t) l.add(e);
		return l;
	}

	public L g(int i) { return get(Math.floorMod(i, size())); }

	public LLi mapped(Function<L, L> f) {
		LLi l = new LLi();
		for (L e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<L> c) {
		for (L e: this) c.accept(e);
	}

	public LLi distinct() { return new LLi(new LinkedHashSet<>(this)); }
}
