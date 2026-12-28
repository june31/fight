package tooltests.bfs;

import java.util.Random;

import tools.bfs.BFSW;
import tools.bfs.BFSWL;
import tools.scanner.Scan;

// Weighted 2D BFS with long weights. Input: a map.
public class CGS_BFSWL {
	public static void main(String[] args) {
		int[][] map = Scan.readMap(4);
		long big = 5_000_000_000L; // Does not fit in an int
		long[][] weights = { { 1, big, big, big, 1 }, { 1, 1, 9 * big, 1, 1 }, { 1, 1, 1, 1, 1 }, { big, big, 1, 1, 1 } };

		BFSWL b = new BFSWL(map, weights).setEnd(0, 3).diffuse(0, 0);
		System.out.println("to (0,3): cost=" + b.weightSum + ", moves=" + b.turn + ", found=" + b.found + ", path=" + b.shortestPath());
		b.setEnd(3, 4).diffuse(0, 0);
		System.out.println("to (3,4): found=" + b.found + ", path=" + b.shortestPath(3, 4));
		b = new BFSWL(map, (l, c) -> big * (l + c)).setEnd(2, 3).diffuse(0, 0);
		System.out.println("rule: cost=" + b.weightSum + ", moves=" + b.turn);

		// Same results as BFSW on small weights, on random maps.
		Random r = new Random(1);
		int diff = 0, found = 0;
		for (int t = 0; t < 2000; t++) {
			int h = 1 + r.nextInt(7), w = 1 + r.nextInt(7);
			int[][] m = new int[h][w], wi = new int[h][w];
			long[][] wl = new long[h][w];
			for (int l = 0; l < h; l++) for (int c = 0; c < w; c++) {
				m[l][c] = r.nextInt(4) == 0 ? '#' : '.';
				wl[l][c] = big * (wi[l][c] = r.nextInt(10));
			}
			BFSW x = new BFSW(m, wi).setEnd(h - 1, w - 1).diffuse(0, 0);
			BFSWL y = new BFSWL(m, wl).setEnd(h - 1, w - 1).diffuse(0, 0);
			if (x.found) found++;
			if (x.found != y.found || x.scanned != y.scanned && !x.found || x.found && x.turn * big != y.weightSum) diff++;
			if (y.found && y.shortestPath().size() != y.turn + 1) diff++;
		}
		System.out.println("random: differences=" + diff + ", found=" + found);
	}
}
