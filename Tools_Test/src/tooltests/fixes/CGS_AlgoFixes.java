package tooltests.fixes;

import java.util.ArrayList;
import java.util.List;

import tools.F;
import tools.dfs.DFSFastSubSet;
import tools.dichotomy.Search;
import tools.enumeration.combinations.SymmetricArrangements;
import tools.enumeration.gray.Gray;
import tools.misc.Copyable;
import tools.structures.sparsetable.SparseTableDouble;
import tools.tuple.LI;

// Regression test for batch 6 of the Tools bug hunt (algorithms).
public class CGS_AlgoFixes {

	public static class Sum implements Copyable<Sum> {
		public double sum;
		public Sum() {}
		public void copyTo(Sum o) { o.sum = sum; }
	}

	static long state;
	static int visited;

	public static void main(String[] args) {
		System.out.println("Search.min=" + Search.min(x -> (x - 10) * (x - 10)) + " maxLong=" + Search.maxLong(x -> -(x - 10) * (x - 10))
				+ " minTrueLong=" + Search.minTrueLong(x -> x >= 5_000_000_000L));
		System.out.println("Search.maxTrue=" + Search.maxTrue(x -> x <= 2_000_000_000) + "/" + Search.maxTrue(x -> x <= -2_000_000_000)
				+ " minTrue=" + Search.minTrue(x -> false) + "/" + Search.minTrue(x -> true) + " minTrueLong=" + Search.minTrueLong(x -> false)
				+ " maxTrueDouble=" + (Search.maxTrueDouble(x -> x <= 1.0 / 3) <= 1.0 / 3)
				+ " reachDouble=" + (Math.abs(Search.reachDouble(1e20, x -> x * 3) * 3 / 1e20 - 1) < 1e-12));

		// Gray: all 2^bits states shall be visited; best score = sum of the positive weights among the first bits.
		for (int bits = 1; bits <= 7; bits++) {
			state = 0;
			visited = 0;
			LI calc = Gray.calc(bits, CGS_AlgoFixes::score, b -> state ^= 1L << b);
			int calcVisited = visited;
			state = 0;
			visited = 0;
			LI fast = Gray.fastCalc(bits, CGS_AlgoFixes::score, () -> state ^= 1, () -> state ^= 2, () -> state ^= 4,
					() -> state ^= 8, () -> state ^= 16, () -> state ^= 32, b -> state ^= 1L << b);
			System.out.println("Gray bits=" + bits + " calc: " + calcVisited + " states, best " + calc.i + " / fastCalc: " + visited + " states, best " + fast.i);
		}

		int count = 0;
		for (List<Integer> l : new SymmetricArrangements<>(new Integer[] { 1, 2, 3, 4 }, 3)) count += l.size() > 0 ? 1 : 0;
		System.out.println("SymmetricArrangements(4 elements, 3): " + count);

		System.out.println("SparseTableDouble min[1,3]: " + new SparseTableDouble(new double[] { 5, 2.5, 7, 1.5 }, Math::min).get(1, 3));

		Integer[] t = new Integer[40];
		for (int i = 0; i < 40; i++) t[i] = i;
		DFSFastSubSet<Integer, Sum> dfs = new DFSFastSubSet<>(t, new Sum());
		System.out.println("DFSFastSubSet 40 elements: " + dfs.findNext((s, x) -> {
			if (x >= 3) return Double.NEGATIVE_INFINITY;
			s.sum += x + 1;
			return s.sum;
		}));

		List<String> l = new ArrayList<>(List.of("a", "b", "c", "d"));
		List<Integer> indexes = new ArrayList<>(List.of(1, 2, 0, 3));
		F.orderOnIndexes(indexes, l);
		System.out.println("orderOnIndexes: " + l + " " + indexes);
	}

	static int score() {
		visited++;
		int[] weights = { 3, -1, 4, -2, -5, -7, -8 };
		int s = 0;
		for (int i = 0; i < weights.length; i++) if ((state >> i & 1) != 0) s += weights[i];
		return s;
	}
}
