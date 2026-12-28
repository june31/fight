package tools.enumeration.combinations;

import java.util.Iterator;

import tools.collections.int32.L;

public class IntArrangements implements Iterable<L> {

	public final int[] tab;
	public final int n;
	public final int c;
	public final long max;

	public IntArrangements(int[] table, int c) {
		tab = table;
		n = table.length;
		this.c = c;
		max = arr(n, c);
	}
	
	public IntArrangements(L t, int c) {
		tab = t.array();
		n = t.size();
		this.c = c;
		max = arr(n, c);
	}

	@Override
	public Iterator<L> iterator() {
		return new Iterator<L>() {
			private long provided = 0;
			public boolean hasNext() { return provided < max; }
			public L next() {
				L l = new L();
				long used = 0;
				long z = provided++;
				for (int i = 0; i < c; i++) {
					int u = n - i;
					int p = (int) Math.floorMod(z, u);
					int x = 0;
					while ((used & 1L<<x) != 0 || p != 0) {
						while ((used & 1L<<x) != 0) x++;
						if (p != 0) { x++; p--; }
					}
					used |= 1L<<x;
					l.add(tab[x]);
					z /= u;
				}
				return l;
			}
		};
	}

	// n * (n-1) * ... (c factors). 0 if c > n
	private static long arr(int n, int c) {
		long m = 1;
		for (int i = 0; i < c; i++) m *= n - i;
		return m;
	}
}
