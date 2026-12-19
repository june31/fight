package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mll extends TreeMap<Long, Long> {
	public Mll() {}
	public Mll(Map<Long, Long> m) { super(m); }
	
	public static Mll of(Object... vals) {
		Mll m = new Mll();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((Long) vals[i], (Long) vals[i + 1]);
		}
		return m;
	}
}
