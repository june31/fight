package tooltests.fixes;

import tools.structures.interval.IntervalContinuousFlatSet;
import tools.structures.interval.IntervalDiscreteFlatSet;

// Regression test for batch 3 of the Tools bug hunt (interval sets).
// Intervals starting at the same value as the queried interval were missed.
public class CGS_IntervalFixes {
	public static void main(String[] args) {
		IntervalDiscreteFlatSet d = new IntervalDiscreteFlatSet();
		d.add(0, 10);
		System.out.println("Discrete contains(0)=" + d.contains(0) + " contains(0,5)=" + d.contains(0, 5) + " contains(0,11)=" + d.contains(0, 11));
		d.add(27, 37);
		d.add(10, 34);
		System.out.println("Discrete after adds: " + d + " contains(10)=" + d.contains(10));
		System.out.println("Discrete addAndExtract(32,40): " + d.addAndExtract(32, 40) + " -> " + d);
		System.out.println("Discrete removeAndExtract(0,3): " + d.removeAndExtract(0, 3) + " -> " + d + ", size " + d.flatSize());
		System.out.println("Discrete intersects(4,4)=" + d.intersects(4, 4) + " intersects(41,50)=" + d.intersects(41, 50));

		IntervalContinuousFlatSet c = new IntervalContinuousFlatSet();
		c.add(0, 10);
		System.out.println("Continuous contains(0,5)=" + c.contains(0, 5) + " contains(0,10.5)=" + c.contains(0, 10.5));
	}
}
