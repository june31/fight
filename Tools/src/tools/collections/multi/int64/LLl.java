package tools.collections.multi.int64;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.int64.Ll;
import tools.collections.string.Ls;

@SuppressWarnings("serial")
public class LLl extends ArrayList<Ll> {

	public LLl() {}
	public LLl(Collection<Ll> c) { super(c); }
	
	public static LLl fromLs(Ls ls) {
		LLl lll = new LLl();
		for (String s: ls) lll.add(new Ll(s));
		return lll;
	}

	public LLl filtered(Predicate<Ll> f) {
		LLl ll = new LLl();
		for (Ll l: this) if (f.test(l)) ll.add(l);
		return ll;
	}

	public static LLl fromLsChars(Ls ls) {
		LLl lll = new LLl();
		for (String s: ls) {
			Ll l = new Ll();
			for (char c: s.toCharArray()) l.add(c);
			lll.add(l);
		}
		return lll;
	}

	public static LLl fromLsDigits(Ls ls) {
		LLl lll = new LLl();
		for (String s: ls) {
			Ll l = new Ll();
			for (char c: s.toCharArray()) l.add(c - '0');
			lll.add(l);
		}
		return lll;
	}
	
	public Ll first() {
		return get(0);
	}
	
	public Ll last() {
		return get(size() - 1);
	}
	
	public LLl copy() {
		LLl lll = new LLl();
		for (Ll l: this) lll.add(l.copy());
		return lll;
	}

	public static LLl of(Ll... t) {
		LLl l = new LLl();
		for (Ll e: t) l.add(e);
		return l;
	}

	public Ll g(int i) { return get(Math.floorMod(i, size())); }

	public LLl mapped(Function<Ll, Ll> f) {
		LLl l = new LLl();
		for (Ll e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Ll> c) {
		for (Ll e: this) c.accept(e);
	}

	public LLl distinct() { return new LLl(new LinkedHashSet<>(this)); }
}
