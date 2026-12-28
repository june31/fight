package tools.math;

import tools.tuple.LL;

// Nouveau: Doit faire un exercice dessus
// Chinese remainders: finds x knowing its remainders by several moduli (cycles of different lengths to be synchronized...).
public class ChineseRemainder {
	// Returns (x, period): the solutions are x + k * period, x is the smallest one >= 0. Returns null if there is none.
	// The moduli do not need to be coprime. Throws ArithmeticException if the period does not fit in a long.
	public static LL solve(long[] remainders, long[] moduli) {
		long x = 0, period = 1;
		for (int i = 0; i < moduli.length; i++) {
			long m = moduli[i];
			long gap = Math.floorMod(remainders[i], m) - x % m;
			long g = Num.gcd(period, m);
			if (gap % g != 0) return null;
			long reduced = m / g;
			long k = Num.mulMod(Math.floorMod(gap / g, reduced), Modular.inverse(period / g, reduced), reduced);
			long newPeriod = Math.multiplyExact(period, reduced);
			x += period * k;
			period = newPeriod;
		}
		return new LL(x, period);
	}
}
