package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

// The keys must be Comparable.
@SuppressWarnings("serial")
public class Moo<A, B> extends TreeMap<A, B> {
	public Moo() {}
	public Moo(Map<A, B> m) { super(m); }

	@SuppressWarnings("unchecked")
	public static <A, B> Moo<A, B> of(Object... vals) {
		Moo<A, B> m = new Moo<>();
		for (int i = 0; i < vals.length; i += 2) m.put((A) vals[i], (B) vals[i + 1]);
		return m;
	}
}
