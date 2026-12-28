package tools.math;

// Nouveau: Doit faire un exercice dessus
// C(n, k), factorials and arrangements modulo a prime (usually 1_000_000_007), for n up to max < mod. Each call is immediate.
public class BinomialMod {
	private final long mod;
	private final long[] fact;
	private final long[] inverse; // of the factorials

	public BinomialMod(int max) { this(max, 1_000_000_007); }
	public BinomialMod(int max, int primeMod) {
		mod = primeMod;
		if (max >= mod) throw new IllegalArgumentException("max shall be lower than the modulus");
		fact = new long[max + 1];
		inverse = new long[max + 1];
		fact[0] = 1;
		for (int i = 1; i <= max; i++) fact[i] = fact[i - 1] * i % mod;
		inverse[max] = Modular.inverse(fact[max], mod);
		for (int i = max; i > 0; i--) inverse[i - 1] = inverse[i] * i % mod;
	}

	public long factorial(int n) { return fact[n]; }

	// Number of ways to choose k elements among n, without order. 0 if k < 0 or k > n
	public long binomial(int n, int k) { return k < 0 || k > n ? 0 : arrangements(n, k) * inverse[k] % mod; }

	// Same with order
	public long arrangements(int n, int k) { return k < 0 || k > n ? 0 : fact[n] * inverse[n - k] % mod; }
}
