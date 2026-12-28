package tools.geometry;

import java.util.TreeSet;

import tools.collections.pos.Lp;
import tools.tuple.Pos;

// Nouveau: Doit faire un exercice dessus
// Convex hull: smallest convex polygon containing all the points (elastic band around nails).
public class ConvexHull {
	// Vertices in order, starting from the smallest one. Points in the middle of an edge are not included.
	public static Lp process(Iterable<Pos> points) {
		TreeSet<Pos> set = new TreeSet<>();
		for (Pos p: points) set.add(p);
		Lp l = new Lp(set);
		if (l.size() < 3) return l;
		Lp hull = half(l);
		Lp back = half(l.reversed());
		hull.removeLast();
		back.removeLast();
		hull.addAll(back);
		return hull;
	}

	private static Lp half(Lp l) {
		Lp h = new Lp();
		for (Pos p: l) {
			while (h.size() > 1 && turn(h.get(h.size() - 2), h.last(), p) <= 0) h.removeLast();
			h.add(p);
		}
		return h;
	}

	private static long turn(Pos a, Pos b, Pos p) { return ((long) b.l - a.l) * ((long) p.c - a.c) - ((long) b.c - a.c) * ((long) p.l - a.l); }
}
