package tools.random;

import java.util.SplittableRandom;

import tools.collections.int32.L;
import tools.collections.pos.Lp;

public class RND {
	private static SplittableRandom r = new SplittableRandom();
	
	public static void setSeed(long seed) { r = new SplittableRandom(seed); }
	
	public static int nextInt(int i) { return r.nextInt(i); }
	public static long nextLong(long l) { return r.nextLong(l); }
	public static boolean nextBoolean() { return r.nextBoolean(); }
	public static double nextDouble(double d) { return r.nextDouble(d); }
	public static double nextDouble(double d1, double d2) { return r.nextDouble(d1, d2); }
	// k distinct elements of l (distinct positions), in random order. Reproducible with setSeed.
	public static L pick(int k, L l) {
		L result = new L();
		for (int i : pickIndexes(k, l.size())) result.add(l.get(i));
		return result;
	}

	public static Lp pickPos(int k, Lp l) {
		Lp result = new Lp();
		for (int i : pickIndexes(k, l.size())) result.add(l.get(i));
		return result;
	}

	// Partial Fisher-Yates: k distinct indexes among 0..n-1.
	private static int[] pickIndexes(int k, int n) {
		if (k < 0 || k > n) throw new IllegalArgumentException("Cannot pick " + k + " elements among " + n + ".");
		int[] t = new int[n];
		for (int i = 0; i < n; i++) t[i] = i;
		for (int i = 0; i < k; i++) {
			int j = i + r.nextInt(n - i);
			int tmp = t[i];
			t[i] = t[j];
			t[j] = tmp;
		}
		return java.util.Arrays.copyOf(t, k);
	}
}
