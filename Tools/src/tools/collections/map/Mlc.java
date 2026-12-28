package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mlc extends TreeMap<Long, Character> {
	public Mlc() {}
	public Mlc(Map<Long, Character> m) { super(m); }

	public static Mlc of(Object... vals) {
		Mlc m = new Mlc();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).longValue(), (Character) vals[i + 1]);
		return m;
	}
}
