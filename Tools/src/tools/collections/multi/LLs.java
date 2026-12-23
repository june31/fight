package tools.collections.multi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import tools.collections.string.Ls;

@SuppressWarnings("serial")
public class LLs extends ArrayList<Ls> {
	public LLs() { }

	public LLs(Iterable<Ls> it) {
		for (Ls i : it) add(i);
	}

	public LLs(Ls... t) {
		for (Ls i : t) add(i);
	}

	public static LLs of(Ls... t) {
		return new LLs(t);
	}
	
	public LLs filtered(Predicate<Ls> f) {
		LLs ll = new LLs();
		for (Ls l: this) if (f.test(l)) ll.add(l);
		return ll;
	}
	
	public Ls getAll() {
		Set<String> all = new LinkedHashSet<>();
		for (Ls ls : this) all.addAll(ls);
		return new Ls(all);
	}
	
	public LLs deepCopy() {
		LLs copy = new LLs();
		for (Ls ls : this) copy.add(new Ls(ls));
		return copy;
	}

	public Ls first() {
		return get(0);
	}
	
	public Ls last() {
		return get(size() - 1);
	}

	public Ls g(int i) { return get(Math.floorMod(i, size())); }

	public LLs mapped(Function<Ls, Ls> f) {
		LLs l = new LLs();
		for (Ls e: this) l.add(f.apply(e));
		return l;
	}

	public void foreach(Consumer<Ls> c) {
		for (Ls e: this) c.accept(e);
	}

	public LLs distinct() { return new LLs(new LinkedHashSet<>(this)); }

	public LLs copy() { return deepCopy(); }
}
