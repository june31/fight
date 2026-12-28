package tools.bfs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

import tools.bfs.util.BFS2DBase;
import tools.collections.pos.Lp;
import tools.function.BiIntToLongFunction;
import tools.tuple.Pos;

// Same as BFSW with long weights.
// The cost is in weightSum (long). Unlike BFSW, turn is the number of moves of the path to (l2, c2).
public final class BFSWL extends BFS2DBase<BFSWL> {

	public BiIntToLongFunction wRule;
	public long weightSum;

	private record Entry(long cost, int l, int c, int fromL, int fromC, int moves) {}

	public BFSWL(int[][] table, long[][] weights) { this(table, (l, c) -> weights[l][c]); }
	public BFSWL(int[][] table, BiIntToLongFunction weightRule) {
		super(table);
		wRule = weightRule;
	}

	// Entering a cell costs wRule(l, c) (shall be >= 0). The start cell costs nothing.
	// sideEffect and endCondition are applied when a cell gets its final (minimal) cost, available in weightSum.
	// found is false if the end condition is never met.
	public BFSWL diffuse(int startLine, int startCol) {
		if (!clean) Arrays.fill(backtrack, 0);
		clean = false;
		long[] best = new long[lineNb * colNb];
		Arrays.fill(best, Long.MAX_VALUE);
		boolean[] settled = new boolean[lineNb * colNb];
		PriorityQueue<Entry> todo = new PriorityQueue<>(Comparator.comparingLong(Entry::cost));

		visited = new Lp();
		turn = 0;
		weightSum = 0;
		found = true;
		scanned = 1;
		l2 = startLine;
		c2 = startCol;
		v2 = map[l2][c2];
		backtrack[startLine * colNb + startCol] = -1;
		if (firstEffect) sideEffect.accept(this);
		if (endCondition.test(this)) return this;
		if (testStart && !moveCondition.test(this)) { found = false; return this; }
		best[startLine * colNb + startCol] = 0;
		todo.add(new Entry(0, startLine, startCol, -1, -1, 0));

		while (!todo.isEmpty()) {
			Entry e = todo.poll();
			int index = e.l * colNb + e.c;
			if (settled[index]) continue; // Obsolete entry
			settled[index] = true;
			visited.add(new Pos(e.l, e.c));
			if (e.fromL >= 0) {
				backtrack[index] = USED_BIT | e.fromL | (((long) e.fromC) << 32);
				scanned++;
				l1 = e.fromL;
				c1 = e.fromC;
				v1 = map[l1][c1];
				l2 = e.l;
				c2 = e.c;
				v2 = map[l2][c2];
				turn = e.moves;
				weightSum = e.cost;
				sideEffect.accept(this);
				if (endCondition.test(this)) return this;
			}
			l1 = e.l;
			c1 = e.c;
			v1 = map[l1][c1];
			l2 = l1; // Set once for moves.apply
			c2 = c1;
			for (Runnable move: moves.apply(this)) {
				l2 = l1; // Set a second time for move.run
				c2 = c1;
				move.run();
				if (!wrap()) continue;
				int index2 = l2 * colNb + c2;
				if (settled[index2]) continue;
				v2 = map[l2][c2];
				if (!moveCondition.test(this)) continue;
				long cost = e.cost + wRule.apply(l2, c2);
				if (cost >= best[index2]) continue;
				best[index2] = cost;
				todo.add(new Entry(cost, l2, c2, l1, c1, e.moves + 1));
			}
		}
		found = false;
		return this;
	}
}
