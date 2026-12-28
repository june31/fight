package tooltests.geometry;

import java.util.Random;

import tools.collections.pos.Lp;
import tools.geometry.ConvexHull;
import tools.geometry.Polygon;
import tools.geometry.Triangle;
import tools.scanner.Scan;
import tools.tuple.Pos;

// Usage and comparison with exhaustive searches. Input: number of random cases.
public class CGS_NewGeometry {
	public static void main(String[] args) {
		int nb = Scan.readInt();
		Lp square = Lp.of(new Pos(0, 0), new Pos(0, 4), new Pos(4, 4), new Pos(4, 0));
		System.out.println("ConvexHull: " + ConvexHull.process(Lp.of(new Pos(1, 1), new Pos(0, 0), new Pos(0, 2), new Pos(0, 4), new Pos(4, 4), new Pos(4, 0), new Pos(0, 0))));
		System.out.println("Polygon: " + Polygon.area(square) + " " + Polygon.perimeter(square) + " " + Polygon.borderPoints(square) + " " + Polygon.innerPoints(square));
		Lp arrow = Lp.of(new Pos(0, 0), new Pos(4, 2), new Pos(0, 4), new Pos(2, 2)); // not convex
		System.out.println("contains: " + Polygon.contains(arrow, new Pos(2, 2)) + " " + Polygon.contains(arrow, new Pos(1, 2)) + " " + Polygon.contains(arrow, new Pos(3, 2)));

		Random r = new Random(1);
		int diff = 0;
		for (int t = 0; t < nb; t++) {
			Lp ps = new Lp(1 + r.nextInt(8), _ -> new Pos(r.nextInt(7), r.nextInt(7)));
			Lp hull = ConvexHull.process(ps);

			// Vertices of the hull: points that are in no triangle nor segment made of other points
			Lp vertices = new Lp();
			Lp unique = ps.distinct();
			for (Pos p: unique) {
				boolean in = false;
				for (Pos a: unique) for (Pos b: unique) for (Pos c: unique) if (!a.equals(p) && !b.equals(p) && !c.equals(p)) in |= inside(a, b, c, p);
				if (!in) vertices.add(p);
			}
			if (!vertices.sortedUp().equals(hull.sortedUp())) diff++;
			if (hull.size() < 3) continue;

			// Star-shaped polygon: hull with one edge folded towards an inner point
			Lp poly = hull.copy();
			Pos in = new Pos(r.nextInt(7), r.nextInt(7));
			long inner = 0, border = 0;
			boolean strict = Polygon.contains(hull, in);
			for (int i = 0; i < hull.size(); i++) strict &= Triangle.area(hull.get(i), hull.g(i + 1), in) > 0;
			if (strict) poly.add(in);
			for (int l = 0; l < 7; l++) for (int c = 0; c < 7; c++) {
				Pos p = new Pos(l, c);
				boolean ref = false, edge = false;
				for (int i = 0; i < hull.size() - (strict ? 1 : 0); i++) ref |= inside(strict ? in : hull.get(0), hull.get(i), hull.g(i + 1), p);
				for (int i = 0; i < poly.size(); i++) edge |= inside(poly.get(i), poly.g(i + 1), poly.g(i + 1), p);
				if (Polygon.contains(poly, p) != ref) diff++;
				if (edge) border++; else if (ref) inner++;
			}
			if (Polygon.borderPoints(poly) != border || Polygon.innerPoints(poly) != inner) diff++;
		}
		System.out.println("random: differences=" + diff);
	}

	// p in the triangle, edges included. Also works for flat triangles.
	private static boolean inside(Pos a, Pos b, Pos c, Pos p) {
		if (Triangle.area(a, b, p) + Triangle.area(b, c, p) + Triangle.area(c, a, p) != Triangle.area(a, b, c)) return false;
		int l1 = Math.min(a.l, Math.min(b.l, c.l)), l2 = Math.max(a.l, Math.max(b.l, c.l));
		int c1 = Math.min(a.c, Math.min(b.c, c.c)), c2 = Math.max(a.c, Math.max(b.c, c.c));
		return l1 <= p.l && p.l <= l2 && c1 <= p.c && p.c <= c2;
	}
}
