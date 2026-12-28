package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.SD;

@SuppressWarnings("serial")
public class Ssd extends TreeSet<SD> {
	public Ssd() { super(Comparator.comparing((SD e) -> e.s).thenComparingDouble(e -> e.d)); }
	public Ssd(Iterable<SD> it) {
		this();
		for (SD e: it) add(e);
	}

	public static Ssd of(SD... t) {
		Ssd s = new Ssd();
		for (SD e: t) s.add(e);
		return s;
	}

	public Lsd toList() {
		Lsd l = new Lsd();
		for (SD e: this) l.add(e);
		return l;
	}
}
