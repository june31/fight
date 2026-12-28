package tools.enumeration.combinations;

import java.util.Iterator;

import tools.collections.int32.L;

public class IntCombinations implements Iterable<L> {

	public final int[] tab;
	public final int n;
	public final int c;
	public final long max;

	public IntCombinations(int[] table, int c) {
		tab = table;
		n = table.length;
		this.c = c;
		max = cnp(n, c);
	}

	public IntCombinations(L t, int c) {
		tab = t.array();
		n = t.size();
		this.c = c;
		max = cnp(n, c);
	}

	@Override
	public Iterator<L> iterator() {
		return new Iterator<L>() {
			private long id = (1L<<c) - 1;
			private long provided = 0;
			public boolean hasNext() { return provided < max; }
			public L next() {
				L l = new L();
				for (int i = 0; i < n; i++) if ((id & 1L<<i) != 0) l.add(tab[i]);
				if (id != 0) { // Next number with the same number of bits
					long low = id & -id;
					long high = id + low;
					id = ((high ^ id) >>> 2) / low | high;
				}
				provided++;
				return l;
			}
		};
	}

	private static long cnp(int n, int p) {
		long m = 1;
		for (int i = 0; i < p; i++) m = m * (n-i) / (i + 1);
		return m;
	}
}
