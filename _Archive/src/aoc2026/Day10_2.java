package aoc2026;

import tools.collections.multi.LLp;
import tools.collections.nested.SLp;
import tools.collections.pos.Lp;
import tools.scanner.Scan;
import tools.strings.S;
import tools.tables.Table;
import tools.tuple.Pos;

public class Day10_2 {
	public static void main(String[] args) {
		int[][] map;
		long mul = 1;
		while ((map = Scan.readMapRaw()) != null) {
			Lp start = new Lp(Table.findAll(map, '@'));
			Lp end = new Lp(Table.findAll(map, 'S'));
			mul *= start.size() == 12 ? special(map, start, end) : bfs(map, start, end);
		}
		S.o("Final:", mul);
	}

	private static int special(int[][] map, Lp start, Lp end) {
		int[][] m = Table.copy(map);
		String s = "DDRRDDLLDDRRRUUUURRDDDDRR";
		for (Pos p: start) {
			for (char c: s.toCharArray()) {
				if (c == 'U' && m[p.l-1][p.c] != '#') p = p.up();
				if (c == 'D' && m[p.l+1][p.c] != '#') p = p.down();
				if (c == 'L' && m[p.l][p.c-1] != '#') p = p.left();
				if (c == 'R' && m[p.l][p.c+1] != '#') p = p.right();
			}
			m[p.l][p.c] = 'X';
		}
		Table.printMap(m);
		S.o("Special", s.length());
		return s.length();
	}

	private static int bfs(int[][] map, Lp start, Lp end) {
		SLp memo = new SLp();
		LLp llp1 = LLp.of(start);
		int depth = 0;
		Loop: while (true) {
			LLp llp2 = new LLp();
			for (Lp lp: llp1) {
				if (memo.contains(lp)) continue;
				if (lp.equals(end)) break Loop;
				memo.add(lp);
				Lp up = new Lp();
				for (Pos p: lp) up.add(new Pos(map[p.l+1][p.c] == '#' ? p.l : p.l+1, p.c));
				llp2.add(up);
				Lp down = new Lp();
				for (Pos p: lp) down.add(new Pos(map[p.l-1][p.c] == '#' ? p.l : p.l-1, p.c));
				llp2.add(down);
				Lp left = new Lp();
				for (Pos p: lp) left.add(new Pos(p.l, map[p.l][p.c-1] == '#' ? p.c : p.c-1));
				llp2.add(left);
				Lp right = new Lp();
				for (Pos p: lp) right.add(new Pos(p.l, map[p.l][p.c+1] == '#' ? p.c : p.c+1));
				llp2.add(right);
			}
			llp1 = llp2;
			depth++;
		}
		S.o("bfs", depth);
		return depth;
	}
}