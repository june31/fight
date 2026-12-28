package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.IL;

@SuppressWarnings("serial")
public class Sil extends TreeSet<IL> {
	public Sil() { super(Comparator.comparingInt((IL e) -> e.index).thenComparingLong(e -> e.value)); }
	public Sil(Iterable<IL> it) {
		this();
		for (IL e: it) add(e);
	}

	public static Sil of(IL... t) {
		Sil s = new Sil();
		for (IL e: t) s.add(e);
		return s;
	}

	public Lil toList() {
		Lil l = new Lil();
		for (IL e: this) l.add(e);
		return l;
	}
}
