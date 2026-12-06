package aoc2026;

import java.util.ArrayList;

import tools.collections.int32.Si;
import tools.collections.map.Mip;
import tools.math.Dist;
import tools.scanner.Scan;
import tools.strings.S;
import tools.structures.graph.node.Node;
import tools.tuple.Pos;

public class Day06_2 {
	public static void main(String[] args) {
		Si all = new Si();
		for (String s: Scan.readRaw()) {
			String[] t1 = s.split("-");
			int i = Integer.parseInt(t1[0]);
			all.add(i);
			for (String t: t1[1].split(",")) Node.buildDual(i, Integer.parseInt(t));
		}

		Mip known = Mip.of(1, new Pos(47, 30), 2, new Pos(29, 59), 3, new Pos(56, 35));
		record Info(int x, int y, int dist) {}
		while (!known.containsKey(2026))
			Loop: for (int i: all) {
				if (known.containsKey(i)) continue;
				var data = new ArrayList<Info>();
				for (var e: known.entrySet()) data.add(new Info(e.getValue().l, e.getValue().c, Node.dist(e.getKey(), i)));
				int c = 0, xx = 0, yy = 0;
				for (int x = 0; x < 100; x++)
					POS: for (int y = 0; y < 100; y++) {
						for (Info info: data) if (Dist.manh(x, y, info.x, info.y) != info.dist) continue POS;
						if (++c == 2) continue Loop;
						xx = x;
						yy = y;
					}
				known.put(i, new Pos(xx, yy));
			}
		S.o(known.get(2026));
	}
}
