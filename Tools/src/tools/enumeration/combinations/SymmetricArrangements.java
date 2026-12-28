package tools.enumeration.combinations;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SymmetricArrangements<A> implements Iterable<List<A>> {

	public final List<A> l;
	public final int n;
	public final int c;
	public final long max;

	public SymmetricArrangements(A[] table, int c) {
		l = new ArrayList<>();
		for (A a: table) l.add(a);
		n = table.length;
		this.c = c;
		max = arr(n, c) / (c<2?1:2);
	}
	
	public SymmetricArrangements(List<A> list, int c) {
		l = list;
		n = list.size();
		this.c = c;
		max = arr(n, c) / (c<2?1:2);
	}

	@Override
	public Iterator<List<A>> iterator() {
		return new Iterator<List<A>>() {
			private long id = 0;
			private long provided = 0;
			public boolean hasNext() { return provided < max; }
			public List<A> next() {
				List<A> list = new ArrayList<>(n);
				do {
					int lowest = n;
					long used = 0;
					long z = id++;
					for (int i = 0; i < c; i++) {
						int u = n - i;
						int p = (int) Math.floorMod(z, u);
						int x = 0;
						while ((used & 1L<<x) != 0 || p != 0) {
							while ((used & 1L<<x) != 0) x++;
							if (p != 0) { x++; p--; }
						}
						if (x < lowest && 2 * i < c-1) lowest = x;
						if (x < lowest && 2 * i > c-1) { list.clear(); break; }
						used |= 1L<<x;
						list.add(l.get(x));
						z /= u;
					}
				} while (list.size() < c);
				provided++;
				return list;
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
