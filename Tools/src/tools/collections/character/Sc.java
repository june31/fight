package tools.collections.character;

import java.util.TreeSet;

@SuppressWarnings("serial")
public class Sc extends TreeSet<Character> {
	public Sc() { super(); }
	public Sc(Iterable<Character> it) {
		this();
		for (Character e: it) add(e);
	}
	public Sc(char[] t) { for (char c: t) add(c); }

	public static Sc of(char... t) {
		Sc s = new Sc();
		for (char e: t) s.add(e);
		return s;
	}

	public Lc toList() {
		Lc l = new Lc();
		for (Character e: this) l.add(e);
		return l;
	}
}
