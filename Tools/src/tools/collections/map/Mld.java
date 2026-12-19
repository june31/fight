package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mld extends TreeMap<Long, Double> {
	public Mld() {}
	public Mld(Map<Long, Double> m) { super(m); }
	
	public static Mld of(Object... vals) {
		Mld m = new Mld();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((Long) vals[i], (Double) vals[i + 1]);
		}
		return m;
	}
}
