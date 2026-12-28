package tools.bfs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.function.IntBinaryOperator;

import tools.bfs.util.BFS2DBase;
import tools.collections.pos.Lp;
import tools.math.Num;
import tools.tuple.Pos;

public final class BFSW extends BFS2DBase<BFSW> {

	public int maxWeight;
	public IntBinaryOperator wRule;

	public BFSW(int[][] table, int[][] weights) {
		this(table, (l, c) -> weights[l][c], Num.max(weights).value);
	}
    public BFSW(int[][] table, int maxWeight) {
    	// Bifunction needs to be set later.
    	this(table, null, maxWeight);
    }
    public BFSW(int[][] table, IntBinaryOperator weightRule, int maxWeight) {
    	super(table);
		wRule = weightRule;
		this.maxWeight = maxWeight;
	}

	// Entering a cell costs wRule(l, c) (shall be >= 0). The start cell costs nothing.
	// sideEffect and endCondition are applied when a cell gets its final (minimal) cost, available in turn.
	// found is false if the end condition is never met.
	public BFSW diffuse(int startLine, int startCol) {
		if (!clean) for (int i = 0; i < backtrack.length; i++) backtrack[i] = 0;
		clean = false;
		int[] best = new int[lineNb * colNb];
		Arrays.fill(best, Integer.MAX_VALUE);
		boolean[] settled = new boolean[lineNb * colNb];
		PriorityQueue<int[]> todo = new PriorityQueue<>(Comparator.comparingInt((int[] e) -> e[0])); // cost, l, c, fromL, fromC

		visited = new Lp();
		turn = 0;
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
		todo.add(new int[] { 0, startLine, startCol, -1, -1 });

		while (!todo.isEmpty()) {
			int[] e = todo.poll();
			int index = e[1] * colNb + e[2];
			if (settled[index]) continue; // Obsolete entry
			settled[index] = true;
			visited.add(new Pos(e[1], e[2]));
			if (e[3] >= 0) {
				backtrack[index] = USED_BIT | e[3] | (((long) e[4]) << 32);
				scanned++;
				l1 = e[3];
				c1 = e[4];
				v1 = map[l1][c1];
				l2 = e[1];
				c2 = e[2];
				v2 = map[l2][c2];
				turn = e[0];
				sideEffect.accept(this);
				if (endCondition.test(this)) return this;
			}
			l1 = e[1];
			c1 = e[2];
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
				int cost = e[0] + wRule.applyAsInt(l2, c2);
				if (cost >= best[index2]) continue;
				best[index2] = cost;
				todo.add(new int[] { cost, l2, c2, l1, c1 });
			}
		}
		found = false;
		return this;
	}
}
