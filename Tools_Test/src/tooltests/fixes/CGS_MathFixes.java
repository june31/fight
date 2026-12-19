package tooltests.fixes;

import java.util.Arrays;
import java.util.Random;

import tools.T;
import tools.Utils;
import tools.collections.int32.L;
import tools.geometry.Circle;
import tools.math.Num;
import tools.math.Primes;
import tools.random.RND;
import tools.strings.S;
import tools.tuple.Pos;

// Regression test for batch 7 of the Tools bug hunt (math and miscellaneous).
public class CGS_MathFixes {
	public static void main(String[] args) {
		System.out.println("lcm: " + Num.lcm(100000, 99999) + " " + Num.lcm(4_000_000_000L, 6_000_000_000L) + " " + Num.lcm(0, 5));
		System.out.println("Circle center: " + Arrays.toString(Circle.findCenter(new Pos(0, 0), new Pos(0, 10000), new Pos(10000, 0))));
		RND.setSeed(1);
		L a = RND.pick(3, L.of(100, 200, 300, 400, 500));
		RND.setSeed(1);
		L b = RND.pick(3, L.of(100, 200, 300, 400, 500));
		System.out.println("RND.pick: elements from the list " + (a.stream().allMatch(x -> x >= 100 && x % 100 == 0)) + ", reproducible " + a.equals(b));
		Utils.RND = new Random(1);
		int[] counts = new int[6];
		for (int i = 0; i < 60000; i++) {
			Integer[] p = { 0, 1, 2 };
			Utils.shuffle(p);
			counts[p[0] * 2 + (p[1] > p[2] ? 1 : 0)]++;
		}
		boolean uniform = Arrays.stream(counts).allMatch(c -> Math.abs(c - 10000) < 500);
		System.out.println("Utils.shuffle uniform: " + uniform);
		System.out.println("T: " + T.isUppercase('A') + T.isUppercase('5') + T.isLowercase('a') + T.isLowercase('#') + T.isNotUppercase('5'));
		try {
			S.count("abc", "");
		} catch (IllegalArgumentException ex) {
			System.out.println("S.count with empty string: " + ex.getMessage());
		}
		long p = 94906297L; // prime, p * p > 2^53 where (int) Math.sqrt is not exact
		System.out.println("Primes of p²: " + Primes.retrieveAllFactorsLong(p * p) + ", of 2^62: " + Primes.retrieveUniqueFactorsLong(1L << 62));
	}
}
