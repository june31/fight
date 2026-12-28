package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.PI;

@SuppressWarnings("serial")
public class Spi extends TreeSet<PI> {
	public Spi() { super(Comparator.comparing((PI e) -> e.p).thenComparingInt(e -> e.i)); }
	public Spi(Iterable<PI> it) {
		this();
		for (PI e: it) add(e);
	}

	public static Spi of(PI... t) {
		Spi s = new Spi();
		for (PI e: t) s.add(e);
		return s;
	}

	public Lpi toList() {
		Lpi l = new Lpi();
		for (PI e: this) l.add(e);
		return l;
	}
}
