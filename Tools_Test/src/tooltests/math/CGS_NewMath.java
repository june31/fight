package tooltests.math;

import java.math.BigInteger;
import java.util.Random;

import tools.collections.int32.L;
import tools.math.BinomialMod;
import tools.math.ChineseRemainder;
import tools.math.Modular;
import tools.math.Num;
import tools.math.Primes;
import tools.math.Sieve;
import tools.math.list.LongestIncreasing;
import tools.scanner.Scan;
import tools.structures.Fenwick;
import tools.structures.segmenttree.SegmentTreeLazy;
import tools.tuple.LL;

// Usage and comparison with simple calculations. Input: number of random cases.
public class CGS_NewMath {
	public static void main(String[] args) {
		int nb = Scan.readInt();
		System.out.println("inverse(3, 7): " + Modular.inverse(3, 7));
		System.out.println("C(1000, 500): " + new BinomialMod(1000).binomial(1000, 500) + " C(5, 2): " + new BinomialMod(5).binomial(5, 2));
		System.out.println("isPrime: " + Num.isPrime(9223372036854775783L) + " " + Num.isPrime(9223372036854775781L) + " " + Num.isPrime(3215031751L));
		Sieve sieve = new Sieve(5000);
		System.out.println("Sieve: " + sieve.primes().size() + " " + sieve.factors(360));
		System.out.println("ChineseRemainder: " + ChineseRemainder.solve(new long[] { 2, 3, 2 }, new long[] { 3, 5, 7 }) + " " + ChineseRemainder.solve(new long[] { 1, 2 }, new long[] { 4, 6 }));
		System.out.println("LongestIncreasing: " + LongestIncreasing.subsequence(L.of(3, 1, 4, 1, 5, 9, 2, 6)));
		Fenwick fen = new Fenwick(new long[] { 1, 2, 3, 4 });
		fen.add(1, 10);
		System.out.println("Fenwick: " + fen.sum(1, 2) + " " + fen.sum(3));
		SegmentTreeLazy seg = new SegmentTreeLazy(6);
		seg.set(0, 3, 5);
		seg.add(2, 5, 1);
		System.out.println("SegmentTreeLazy: " + seg.sum(0, 5) + " " + seg.min(0, 5) + " " + seg.max(0, 5));

		Random r = new Random(1);
		int diff = 0;
		for (int i = 0; i <= 5000; i++) {
			if (Num.isPrime((long) i) != Num.isPrime(i) || sieve.isPrime(i) != Num.isPrime(i)) diff++;
			if (i > 0 && !sieve.factors(i).mapped(x -> x).toString().equals(Primes.retrieveAllFactorsLong(i).toString())) diff++;
		}
		BinomialMod bin = new BinomialMod(60, 101);
		for (int t = 0; t < nb; t++) {
			long x = r.nextLong() >>> 1 + r.nextInt(50) | 1;
			if (Num.isPrime(x) != BigInteger.valueOf(x).isProbablePrime(40)) diff++;
			long m = 2 + (r.nextLong() >>> 1 + r.nextInt(60)) % (Long.MAX_VALUE - 2), a = r.nextLong();
			if (Num.gcd(Math.floorMod(a, m), m) == 1 && Modular.inverse(a, m) != BigInteger.valueOf(a).modInverse(BigInteger.valueOf(m)).longValue()) diff++;
			int n = r.nextInt(61), k = r.nextInt(63) - 1;
			BigInteger c = k < 0 || k > n ? BigInteger.ZERO : BigInteger.ONE;
			for (int i = 0; i < k && c.signum() > 0; i++) c = c.multiply(BigInteger.valueOf(n - i)).divide(BigInteger.valueOf(i + 1));
			if (bin.binomial(n, k) != c.mod(BigInteger.valueOf(101)).longValue()) diff++;

			// Chinese remainders
			long[] ms = r.longs(1 + r.nextInt(3), 1, 13).toArray(), rs = new long[ms.length];
			for (int i = 0; i < ms.length; i++) rs[i] = r.nextInt(30) - 10;
			LL crt = ChineseRemainder.solve(rs, ms);
			long period = Num.lcm(ms), first = -1;
			for (long i = 0; i < period && first < 0; i++) {
				boolean ok = true;
				for (int j = 0; j < ms.length; j++) ok &= Math.floorMod(i - rs[j], ms[j]) == 0;
				if (ok) first = i;
			}
			if (first < 0 ? crt != null : crt == null || crt.a != first || crt.b != period) diff++;

			// Increasing subsequences
			L l = new L(r.nextInt(9), _ -> r.nextInt(6));
			for (boolean strict: new boolean[] { true, false }) {
				int best = 0;
				for (int s = 0; s < 1 << l.size(); s++) {
					L sub = new L();
					for (int i = 0; i < l.size(); i++) if ((s >> i & 1) == 1) sub.add(l.get(i));
					if (increasing(sub, strict)) best = Math.max(best, sub.size());
				}
				L ix = LongestIncreasing.indexes(l, strict);
				if (ix.size() != best || !increasing(ix, true) || !increasing(ix.mapped(l::get), strict)) diff++;
			}

			// Sums and lazy updates
			long[] v = r.longs(1 + r.nextInt(12), -9, 9).toArray();
			Fenwick f = new Fenwick(v);
			SegmentTreeLazy st = new SegmentTreeLazy(v);
			for (int o = 0; o < 20; o++) {
				int from = r.nextInt(v.length), to = from + r.nextInt(v.length - from), z = r.nextInt(20) - 10;
				boolean set = r.nextBoolean();
				if (set) st.set(from, to, z); else st.add(from, to, z);
				for (int i = from; i <= to; i++) {
					v[i] = set ? z : v[i] + z;
					if (set) f.set(i, z); else f.add(i, z);
				}
				from = r.nextInt(v.length);
				to = from + r.nextInt(v.length - from);
				long sum = 0, min = Long.MAX_VALUE, max = Long.MIN_VALUE;
				for (int i = from; i <= to; i++) {
					sum += v[i];
					min = Math.min(min, v[i]);
					max = Math.max(max, v[i]);
				}
				if (f.sum(from, to) != sum || st.sum(from, to) != sum || st.min(from, to) != min || st.max(from, to) != max) diff++;
			}
		}
		System.out.println("random: differences=" + diff);
	}

	private static boolean increasing(L l, boolean strict) {
		for (int i = 1; i < l.size(); i++) if (l.get(i) < l.get(i - 1) || strict && l.get(i).equals(l.get(i - 1))) return false;
		return true;
	}
}
