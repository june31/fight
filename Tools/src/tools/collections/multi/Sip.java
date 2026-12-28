package tools.collections.multi;

import java.util.Comparator;
import java.util.TreeSet;

import tools.tuple.IP;

@SuppressWarnings("serial")
public class Sip extends TreeSet<IP> {
	public Sip() { super(Comparator.comparingInt((IP e) -> e.i).thenComparing(e -> e.p)); }
	public Sip(Iterable<IP> it) {
		this();
		for (IP e: it) add(e);
	}

	public static Sip of(IP... t) {
		Sip s = new Sip();
		for (IP e: t) s.add(e);
		return s;
	}

	public Lip toList() {
		Lip l = new Lip();
		for (IP e: this) l.add(e);
		return l;
	}
}
