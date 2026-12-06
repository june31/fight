package aoc2026;

import tools.collections.map.Msls;
import tools.collections.string.Ls;
import tools.scanner.Scan;
import tools.strings.S;

public class Day06_1 {
	public static void main(String[] args) {
		Msls m = new Msls();
		for (String s: Scan.readRaw()) {
			String[] t1 = s.split("-");
			String[] t2 = t1[1].split(",");
			for (String t: t2) {
				m.add(t1[0], t);
				m.add(t, t1[0]);
			}
		}
		
		while (m.size() != 1) {
			Ls rem = new Ls();
			for (var e: m.entrySet()) if (e.getValue().size() < 4) rem.add(e.getKey());
			for (String r: rem) m.remove(r);
			for (Ls l: m.values()) l.removeAll(rem);
		}
		S.o(m.keySet().iterator().next());
	}
}
