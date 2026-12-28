package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.SP;

@SuppressWarnings("serial")
public class Ssp extends TreeSet<SP> {
	public Ssp() { super(Comparator.comparing((SP e) -> e.s).thenComparing(e -> e.p)); }
	public Ssp(Iterable<SP> it) {
		this();
		for (SP e: it) add(e);
	}

	public static Ssp of(SP... t) {
		Ssp s = new Ssp();
		for (SP e: t) s.add(e);
		return s;
	}

	public Lsp toList() {
		Lsp l = new Lsp();
		for (SP e: this) l.add(e);
		return l;
	}
}
