package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.IIL;

@SuppressWarnings("serial")
public class Siil extends TreeSet<IIL> {
	public Siil() { super(Comparator.comparingInt((IIL e) -> e.line).thenComparingInt(e -> e.col).thenComparingLong(e -> e.value)); }
	public Siil(Iterable<IIL> it) {
		this();
		for (IIL e: it) add(e);
	}

	public static Siil of(IIL... t) {
		Siil s = new Siil();
		for (IIL e: t) s.add(e);
		return s;
	}

	public Liil toList() {
		Liil l = new Liil();
		for (IIL e: this) l.add(e);
		return l;
	}
}
