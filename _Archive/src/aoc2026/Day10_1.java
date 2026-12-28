package aoc2026;

import tools.bfs.BFS;
import tools.scanner.Scan;
import tools.strings.S;
import tools.tables.Table;
import tools.tuple.Pos;

public class Day10_1 {
	public static void main(String[] args) {
		long mul = 1;
		int[][] map;
		while ((map = Scan.readMapRaw()) != null) {
			int sum = 0;
			BFS bfs = new BFS(map).setEnd('S');
			for (Pos p: Table.findAll(map, '@')) {
				sum += bfs.diffuse(p).turn;
			}
			mul *= sum;
		}
		S.o(mul);
	}
}
