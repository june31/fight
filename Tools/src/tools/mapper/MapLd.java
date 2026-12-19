package tools.mapper;

import tools.collections.float64.Ld;
import tools.collections.int32.L;
import tools.collections.int64.Ll;
import tools.collections.string.Ls;

public class MapLd {
	public static Ld fromL(L l) {
		Ld ld = new Ld();
		for (int x: l) ld.add((double) x);
		return ld;
	}

	// Values are rounded to the nearest integer.
	public static L toL(Ld ld) {
		L l = new L();
		for (double x: ld) l.add((int) Math.round(x));
		return l;
	}

	public static Ld fromLl(Ll ll) {
		Ld ld = new Ld();
		for (long x: ll) ld.add((double) x);
		return ld;
	}

	// Values are rounded to the nearest integer.
	public static Ll toLl(Ld ld) {
		Ll ll = new Ll();
		for (double x: ld) ll.add(Math.round(x));
		return ll;
	}

	public static Ld fromLs(Ls ls) {
		Ld ld = new Ld();
		for (String s: ls) ld.add(Double.parseDouble(s));
		return ld;
	}

	public static Ls toLs(Ld ld) {
		Ls ls = new Ls();
		for (double x: ld) ls.add("" + x);
		return ls;
	}
}
