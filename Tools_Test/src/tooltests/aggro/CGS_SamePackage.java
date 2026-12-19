package tooltests.aggro;

import tools.collections.multi.Lii;
import tools.scanner.list.ScanLii;
import tools.tuple.II;

// Aggro regression: ScanLii uses ScanL (same package) without importing it.
// ScanL shall be aggregated anyway.
public class CGS_SamePackage {
	public static void main(String[] args) {
		Lii pairs = ScanLii.readRaw();
		long sum = 0;
		for (II p : pairs) sum += (long) p.i * p.v;
		System.out.println(pairs.size() + " pairs, sum of products: " + sum);
	}
}
