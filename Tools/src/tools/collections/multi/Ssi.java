package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.SI;

@SuppressWarnings("serial")
public class Ssi extends TreeSet<SI> {
	public Ssi() { super(Comparator.comparing((SI e) -> e.s).thenComparingInt(e -> e.i)); }
	public Ssi(Iterable<SI> it) {
		this();
		for (SI e: it) add(e);
	}

	public static Ssi of(SI... t) {
		Ssi s = new Ssi();
		for (SI e: t) s.add(e);
		return s;
	}

	public Lsi toList() {
		Lsi l = new Lsi();
		for (SI e: this) l.add(e);
		return l;
	}
}
