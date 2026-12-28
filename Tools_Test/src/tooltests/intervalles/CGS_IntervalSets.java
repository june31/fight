package tooltests.intervalles;

import tools.structures.interval.IntervalContinuousFlatSet;
import tools.structures.interval.IntervalDiscreteFlatSet;

public class CGS_IntervalSets {
	public static void main(String[] args) {
		System.out.println("--- Discrete");
		discrete();
		System.out.println("--- Continuous");
		continuous();
	}

	private static void discrete() {
		IntervalDiscreteFlatSet m;

		System.out.println("Removal");
		m = new IntervalDiscreteFlatSet();
		m.add(20, 30);
		m.remove(0, 0);
		System.out.println("Final: " + m);
		System.out.println();
		
		System.out.println("Removal and extraction");
		m = new IntervalDiscreteFlatSet();
		m.add(9, 12);
		m.add(14, 17);
		m.add(21, 22);
		m.add(26, 35);
		System.out.println("Initial: " + m);
		System.out.println("Extracted: " + m.removeAndExtract(10, 30));
		System.out.println("Final: " + m);
		System.out.println();
		
		System.out.println("Addition");
		m = new IntervalDiscreteFlatSet();
		m.add(20, 30);
		m.add(0, 10);
		System.out.println("Final: " + m);
		System.out.println();
		
		System.out.println("Addition and extraction");
		m = new IntervalDiscreteFlatSet();
		m.add(0, 10);
		System.out.println("Initial: " + m);
		System.out.println("Extracted: " + m.addAndExtract(4, 6));
		System.out.println("Final: " + m);
		System.out.println();
	}

	private static void continuous() {
		IntervalContinuousFlatSet m;

		System.out.println("Removal");
		m = new IntervalContinuousFlatSet();
		m.add(10, 40);
		m.remove(20, 30);
		System.out.println("Final: " + m);
		System.out.println();
		
		System.out.println("Removal and extraction");
		m = new IntervalContinuousFlatSet();
		m.add(10, 40);
		System.out.println("Initial: " + m);
		System.out.println("Extracted: " + m.removeAndExtract(20, 30));
		System.out.println("Final: " + m);
		System.out.println();
		
		System.out.println("Addition");
		m = new IntervalContinuousFlatSet();
		m.add(10, 20);
		m.add(11, 13);
		System.out.println("Final: " + m);
		System.out.println();
		
		System.out.println("Addition and extraction");
		m = new IntervalContinuousFlatSet();
		m.add(0, 10);
		System.out.println("Initial: " + m);
		System.out.println("Extracted: " + m.addAndExtract(4, 6));
		System.out.println("Final: " + m);
		System.out.println();
	}
}
