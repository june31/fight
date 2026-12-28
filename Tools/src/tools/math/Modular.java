package tools.math;

// Nouveau: Doit faire un exercice dessus
// Division modulo m: a / b % m = a * inverse(b, m) % m.
public class Modular {
	// x in [0, m[ such that a * x % m = 1. a and m shall be coprime (always true if m is prime and does not divide a).
	public static long inverse(long a, long m) {
		long r = m, newR = Math.floorMod(a, m);
		long x = 0, newX = 1;
		while (newR != 0) { // Extended Euclid
			long q = r / newR;
			long t = r - q * newR;
			r = newR;
			newR = t;
			t = x - q * newX;
			x = newX;
			newX = t;
		}
		if (r != 1) throw new ArithmeticException(a + " has no inverse modulo " + m);
		return Math.floorMod(x, m);
	}
}
