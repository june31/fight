package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mdc extends TreeMap<Double, Character> {
	public Mdc() {}
	public Mdc(Map<Double, Character> m) { super(m); }

	public static Mdc of(Object... vals) {
		Mdc m = new Mdc();
		for (int i = 0; i < vals.length; i += 2) m.put(((Number) vals[i]).doubleValue(), (Character) vals[i + 1]);
		return m;
	}
}
