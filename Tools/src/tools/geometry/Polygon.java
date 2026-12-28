package tools.geometry;

import java.util.List;

import tools.tuple.Pos;

// Nouveau: Doit faire un exercice dessus
// Simple polygon (convex or not, without crossing edges), given by its vertices in order.
public class Polygon {
	// Twice the area: exact, always an integer
	public static long doubleArea(List<Pos> ps) {
		long s = 0;
		for (int i = 0; i < ps.size(); i++) {
			Pos p = ps.get(i), q = ps.get((i + 1) % ps.size());
			s += (long) p.l * q.c - (long) p.c * q.l;
		}
		return Math.abs(s);
	}

	public static double area(List<Pos> ps) { return doubleArea(ps) / 2d; }

	public static double perimeter(List<Pos> ps) {
		double s = 0;
		for (int i = 0; i < ps.size(); i++) {
			Pos p = ps.get(i), q = ps.get((i + 1) % ps.size());
			s += Math.hypot((double) p.l - q.l, (double) p.c - q.c);
		}
		return s;
	}

	// Number of points with integer coordinates on the edges
	public static long borderPoints(List<Pos> ps) {
		long s = 0;
		for (int i = 0; i < ps.size(); i++) {
			Pos p = ps.get(i), q = ps.get((i + 1) % ps.size());
			long a = Math.abs((long) p.l - q.l), b = Math.abs((long) p.c - q.c);
			while (b != 0) { long t = a % b; a = b; b = t; }
			s += a;
		}
		return s;
	}

	// Number of points with integer coordinates strictly inside (Pick's theorem)
	public static long innerPoints(List<Pos> ps) { return (doubleArea(ps) - borderPoints(ps)) / 2 + 1; }

	// True if p is inside or on an edge
	public static boolean contains(List<Pos> ps, Pos p) {
		boolean in = false;
		for (int i = 0; i < ps.size(); i++) {
			Pos a = ps.get(i), b = ps.get((i + 1) % ps.size());
			long turn = ((long) b.l - a.l) * ((long) p.c - a.c) - ((long) b.c - a.c) * ((long) p.l - a.l);
			if (turn == 0 && Math.min(a.l, b.l) <= p.l && p.l <= Math.max(a.l, b.l) && Math.min(a.c, b.c) <= p.c && p.c <= Math.max(a.c, b.c)) return true;
			if (a.l > p.l != b.l > p.l && turn > 0 == b.l > a.l) in = !in;
		}
		return in;
	}
}
