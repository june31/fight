package tools.collections.int64;

import java.util.TreeSet;

@SuppressWarnings("serial")
public class Sl extends TreeSet<Long> {
	public Sl() { super(); }
	public Sl(Iterable<Long> it) {
		this();
		for (Long e : it) add(e);
	}

	public static Sl of(long... t) {
		Sl s = new Sl();
		for (long e : t) s.add(e);
		return s;
	}

	public Ll toList() {
		Ll l = new Ll();
		for (long e : this) l.add(e);
		return l;
	}

	public long sum() {
		long s = 0;
		for (long e : this) s += e;
		return s;
	}
}
