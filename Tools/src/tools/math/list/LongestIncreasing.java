package tools.math.list;

import tools.collections.int32.L;

// Nouveau: Doit faire un exercice dessus
// Longest increasing subsequence, in n log(n): 3 1 4 1 5 -> 3 4 5 or 1 4 5.
public class LongestIncreasing {
	// Strictly increasing
	public static L subsequence(L l) { return indexes(l, true).mapped(l::get); }
	// Consecutive values may be equal
	public static L subsequenceOrEqual(L l) { return indexes(l, false).mapped(l::get); }

	// Indexes of the elements of the subsequence
	public static L indexes(L l, boolean strict) {
		int n = l.size();
		int[] last = new int[n]; // index of the smallest last element, for each length - 1
		int[] previous = new int[n];
		int size = 0;
		for (int i = 0; i < n; i++) {
			int x = l.get(i);
			int a = 0, b = size;
			while (a < b) {
				int m = (a + b) / 2;
				int y = l.get(last[m]);
				if (y < x || !strict && y == x) a = m + 1;
				else b = m;
			}
			previous[i] = a == 0 ? -1 : last[a - 1];
			last[a] = i;
			if (a == size) size++;
		}
		int[] res = new int[size];
		for (int i = size - 1, k = size == 0 ? -1 : last[size - 1]; i >= 0; i--, k = previous[k]) res[i] = k;
		return new L(res);
	}
}
