package tools.structures;

// Nouveau: Doit faire un exercice dessus
// Fenwick tree (binary indexed tree): sums of intervals of a table whose values change, in log(n).
// Shorter and faster than SegmentTreeLong, but only for sums.
public class Fenwick {
	private final long[] t; // from index 1
	private final int n;

	public Fenwick(int size) {
		n = size;
		t = new long[n + 1];
	}

	public Fenwick(long[] vals) {
		this(vals.length);
		for (int i = 1; i <= n; i++) {
			t[i] += vals[i - 1];
			int j = i + (i & -i);
			if (j <= n) t[j] += t[i];
		}
	}

	// Adds v to the value i
	public void add(int i, long v) { for (i++; i <= n; i += i & -i) t[i] += v; }

	public void set(int i, long v) { add(i, v - get(i)); }

	public long get(int i) { return sum(i, i); }

	// Sum of the values 0 to b included
	public long sum(int b) {
		long s = 0;
		for (b++; b > 0; b -= b & -b) s += t[b];
		return s;
	}

	// Sum of the values a to b included
	public long sum(int a, int b) { return a > b ? 0 : sum(b) - sum(a - 1); }
}
