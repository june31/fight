package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings("serial")
public class Mcc extends TreeMap<Character, Character> {
	public Mcc() {}
	public Mcc(Map<Character, Character> m) { super(m); }

	public static Mcc of(char... t) {
		Mcc m = new Mcc();
		for (int i = 0; i < t.length; i += 2) m.put(t[i], t[i + 1]);
		return m;
	}
}
