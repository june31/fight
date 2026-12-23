package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.multi.LLo;
import tools.collections.object.Lo;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SLo<T> extends LinkedHashSet<Lo<T>> {
	public SLo() {}
	public SLo(Iterable<Lo<T>> it) { for (Lo<T> e: it) add(e); }

	@SafeVarargs
	public static <T> SLo<T> of(Lo<T>... t) {
		SLo<T> s = new SLo<>();
		for (Lo<T> e: t) s.add(e);
		return s;
	}

	public LLo<T> toList() {
		return new LLo<>(this);
	}
}
