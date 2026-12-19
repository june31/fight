package tools.geometry;

import tools.tuple.Pos;

public class Triangle {
	public static double area(Pos a, Pos b, Pos c) {
		return Math.abs(((long) a.c*(b.l-c.l) + (long) b.c*(c.l-a.l) + (long) c.c*(a.l-b.l)) / 2.0d);
	}
}
