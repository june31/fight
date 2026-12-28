package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mcp extends TreeMap<Character, Pos> {
	public Mcp() {}
	public Mcp(Map<Character, Pos> m) { super(m); }

	public static Mcp of(Object... vals) {
		Mcp m = new Mcp();
		for (int i = 0; i < vals.length; i += 2) m.put((Character) vals[i], (Pos) vals[i + 1]);
		return m;
	}
}
