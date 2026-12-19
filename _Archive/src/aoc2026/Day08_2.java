package aoc2026;

import tools.dichotomy.Search;
import tools.scanner.Scan;
import tools.strings.S;

public class Day08_2 {
	private static char[] seed = Scan.readLine().split(" ")[1].toCharArray();
	public static void main(String[] args) {
		long start = 100_000_000_000_000l + Long.parseLong(Scan.readLine().split(" ")[2]);
		int length = Integer.parseInt(Scan.readLine().split(" ")[2]);
		for (int i = 0; i < length; i++) {
			S.p(rec(start - 1 + i));
		}
	}
	
	private static char rec(long v) {
		if (v < seed.length) return seed[(int) v];
		long n = Search.maxTrueLong(l -> l*(l-1)/2 < v-seed.length+1) - 1;
		long s = n*(n+1)/2 - v + seed.length;
		return rec(2 * n + s);
	}
}
