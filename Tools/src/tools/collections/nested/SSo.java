package tools.collections.nested;

import java.util.LinkedHashSet;

import tools.collections.object.So;

// Hash-based, insertion order: do not modify an element once it is in the set.
@SuppressWarnings("serial")
public class SSo<T> extends LinkedHashSet<So<T>> {
	public SSo() {}
	public SSo(Iterable<So<T>> it) { for (So<T> e: it) add(e); }

	@SafeVarargs
	public static <T> SSo<T> of(So<T>... t) {
		SSo<T> s = new SSo<>();
		for (So<T> e: t) s.add(e);
		return s;
	}

	public LSo<T> toList() {
		return new LSo<>(this);
	}
}
