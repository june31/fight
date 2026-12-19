package aoc2026;

import java.util.List;

import tools.collections.map.Mslo;
import tools.collections.map.Msp;
import tools.collections.string.Ls;
import tools.scanner.Scan;
import tools.strings.S;
import tools.tuple.Pos;

public class Day07_1 {
	public static void main(String[] args) {
		Msp m = new Msp();
		m.put("", null);
		record Info(List<String> deps, Pos coord) {}
		Mslo<Info> remaining = new Mslo<>();
		for (String in: Scan.readRaw()) {
			String[] t = in.split(" ");
			if (t[2].equals("at")) {
				String[] t2 = t[3].split(",");
				m.put(t[0], new Pos(Integer.parseInt(t2[0]), Integer.parseInt(t2[1])));
			}
			else if (t[2].equals("between")) {
				remaining.add(t[3], new Info(List.of("", t[0], t[5]), null));
				remaining.add(t[0], new Info(List.of(t[3], "", t[5]), null));
				remaining.add(t[5], new Info(List.of(t[3], t[0], ""), null));
			}
			else {
				String[] t2 = t[2].split(",");
				int dx = Integer.parseInt(t2[0]);
				int dy = Integer.parseInt(t2[1]);
				remaining.add(t[0], new Info(List.of(t[4]), new Pos(dx, dy)));			
				remaining.add(t[4], new Info(List.of(t[0]), new Pos(-dx, -dy)));
			}
		}

		while (!m.containsKey("SHOVEL")) {
			Ls toRemove = new Ls();
			for (var e: remaining.entrySet()) {
				String k = e.getKey();
				List<Info> li = e.getValue();
				if (m.containsKey(k)) {
					toRemove.add(k);
					continue;
				}
				Loop: for (Info i: li) {
					for (String dep: i.deps) if (!m.containsKey(dep)) continue Loop;
					toRemove.add(k);
					if (i.coord == null) {
						Pos p1 = m.get(i.deps.get(0));
						Pos p2 = m.get(i.deps.get(1));
						Pos p3 = m.get(i.deps.get(2));
						if (p1 == null) m.put(k, new Pos(2*p2.l-p3.l, 2*p2.c-p3.c));
						else if (p2 == null) m.put(k, new Pos((p1.l + p3.l)/2, (p1.c + p3.c)/2));
						else m.put(k, new Pos(2*p2.l-p1.l, 2*p2.c-p1.c));
					} else {
						Pos p = m.get(i.deps.get(0));
						m.put(k, new Pos(p.l + i.coord.l, p.c + i.coord.c));
					}
				}
			}
			if (toRemove.contains("SHOVEL")) S.o("SHOVEL!");
			if (toRemove.contains("X")) S.o("X!");
			S.o(remaining.size());
			for (String key: toRemove) remaining.remove(key);
		}

		S.o(m.get("SHOVEL"));
		S.o(m.get("X"));
	}
}
