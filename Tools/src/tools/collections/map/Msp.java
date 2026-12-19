package tools.collections.map;

import java.util.Map;
import java.util.TreeMap;

import tools.tuple.Pos;

@SuppressWarnings("serial")
public class Msp extends TreeMap<String, Pos> {
	public Msp() {}
	public Msp(Map<String, Pos> m) { super(m); }
	
	public static Msp of(Object... vals) {
		Msp m = new Msp();
		for (int i = 0; i < vals.length; i += 2) {
			m.put((String) vals[i], (Pos) vals[i + 1]);
		}
		return m;
	}
	
	public Msp(String[][] map) {
		for (int l = 0; l < map.length; l++) {
			for (int c = 0; c < map[0].length; c++) {
				put(map[l][c], new Pos(l, c));
			}
		}
	}
}