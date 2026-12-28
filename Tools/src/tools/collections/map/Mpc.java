package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Mpc extends TreeMap<Pos, Character> {
	public Mpc() {}
	public Mpc(Map<Pos, Character> m) { super(m); }

	public static Mpc of(Object... vals) {
		Mpc m = new Mpc();
		for (int i = 0; i < vals.length; i += 2) m.put((Pos) vals[i], (Character) vals[i + 1]);
		return m;
	}

	public Character get(int l, int c) { return get(new Pos(l, c)); }

	public Character put(int l, int c, char v) { return put(new Pos(l, c), v); }
}
