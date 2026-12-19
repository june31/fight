package tools.bfs;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;

import tools.bfs.util.BFSMonoBase;
import tools.tuple.IL;

// Weighted BFS: entering node i costs weights[i] (shall be >= 0). The start node costs nothing.
// The end condition is tested on 'id' when its node gets its final (minimal) cost, available in weightSum.
// diffuse returns the number of moves of the found path (or of the last settled node if none is found).
public final class BFSWMono extends BFSMonoBase {

	public int[] weights;
	public long weightSum;

	public BFSWMono(int n, int[] weights) {
		super(n);
		this.weights = weights;
	}

	@Override
	public int diffuse(int s, BooleanSupplier end) {
		endCondition = end;
		if (!clean) for (int i = 0; i < backtrack.length; i++) backtrack[i] = 0;
		clean = false;
		boolean[] settled = new boolean[size];
		long[] cost = new long[size];
		int[] steps = new int[size];
		PriorityQueue<IL> todo = new PriorityQueue<>(Comparator.comparingLong((IL il) -> il.value));
		todo.add(new IL(s, 0l));
		backtrack[s] = -1;
		found = true;
		scanned = 1;
		turn = 0;

		while (!todo.isEmpty()) {
			IL il = todo.poll();
			int from = il.index;
			if (settled[from]) continue; // Obsolete entry
			settled[from] = true;
			id = from;
			weightSum = il.value;
			turn = steps[from];
			if (endCondition.getAsBoolean()) return turn;
			for (IntSupplier ism: moves.get(from)) {
				int id2 = ism.getAsInt();
				if (settled[id2]) continue;
				long w2 = il.value + weights[id2];
				if (backtrack[id2] != 0 && w2 >= cost[id2]) continue;
				if (backtrack[id2] == 0) scanned++;
				backtrack[id2] = USED_BIT | from;
				cost[id2] = w2;
				steps[id2] = steps[from] + 1;
				todo.add(new IL(id2, w2));
			}
		}
		found = false;
		return turn;
	}
}
