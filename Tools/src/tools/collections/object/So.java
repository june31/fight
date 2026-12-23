package tools.collections.object;

import java.util.TreeSet;

// The elements must be Comparable.
@SuppressWarnings("serial")
public class So<T> extends TreeSet<T> {
	public So() { super(); }
	public So(Iterable<T> it) {
		this();
		for (T e: it) add(e);
	}

	@SafeVarargs
	public static <T> So<T> of(T... t) {
		So<T> s = new So<>();
		for (T e: t) s.add(e);
		return s;
	}

	public Lo<T> toList() {
		Lo<T> l = new Lo<>();
		for (T e: this) l.add(e);
		return l;
	}
}
