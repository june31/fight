package tools.math;

import tools.collections.int32.L;

// Nouveau: Doit faire un exercice dessus
// Sieve: all the primes up to n at once, then immediate primality test and fast factorization of any number up to n.
public class Sieve {
	private final int[] smallest; // smallest prime factor

	public Sieve(int n) {
		smallest = new int[n + 1];
		for (int i = 2; i <= n; i++) {
			if (smallest[i] != 0) continue;
			smallest[i] = i;
			for (long j = (long) i * i; j <= n; j += i) if (smallest[(int) j] == 0) smallest[(int) j] = i;
		}
	}

	public boolean isPrime(int x) { return x > 1 && smallest[x] == x; }

	public L primes() {
		L l = new L();
		for (int i = 2; i < smallest.length; i++) if (smallest[i] == i) l.add(i);
		return l;
	}

	// Prime factors in increasing order, repeated: 12 -> 2, 2, 3
	public L factors(int x) {
		L l = new L();
		for (; x > 1; x /= smallest[x]) l.add(smallest[x]);
		return l;
	}
}
