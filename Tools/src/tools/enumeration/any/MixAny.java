package tools.enumeration.any;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import tools.enumeration.permutations.MixPermutations;

public class MixAny<A> implements Iterable<List<A>> {

	private final List<A> l;
	private final int n;
	private final long max;

	public MixAny(List<A> list) {
		l = list;
		n = list.size();
		max = 1L << n;
	}

	public MixAny(A[] tab) {
		this(Arrays.asList(tab));
	}

	@Override
	public Iterator<List<A>> iterator() {
		return new Iterator<List<A>>() {
			private Iterator<List<A>> subIterator;
			private long id = 0;
			public boolean hasNext() { 
				if (subIterator != null && subIterator.hasNext()) return true;
				return id < max;
			}
			public List<A> next() {
				if (subIterator != null && subIterator.hasNext()) return subIterator.next();
				List<A> list = new ArrayList<>();
				for (int i = 0; i < n; i++) if ((id & 1L<<i) != 0) list.add(l.get(i));
				subIterator = new MixPermutations<A>(list).iterator();
				id++;
				return subIterator.next(); 
			}
		};
	}
}
