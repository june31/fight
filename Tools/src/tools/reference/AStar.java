package tools.reference;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToLongBiFunction;
import java.util.function.ToLongFunction;

// Nouveau: Doit faire un exercice dessus
// A*: Dijkstra guided by an estimation of the remaining cost. Works on any state having equals and hashCode (Pos, record, String...).
// The result is optimal if the estimation is never above the real remaining cost (e.g. Dist.manh on a map without diagonals).
public class AStar<S> {
	private record Entry<S>(S state, long cost, long estimation) {}

	private final Function<S, ? extends Iterable<S>> moves;
	private final ToLongBiFunction<S, S> costs;
	private final ToLongFunction<S> estimate;
	private final Map<S, Long> best = new HashMap<>();
	private final Map<S, S> previous = new HashMap<>();
	public int scanned;
	public S end; // state reached by the last search, null if none

	// costs: cost of the move from a state to a next one (>= 0)
	public AStar(Function<S, ? extends Iterable<S>> moves, ToLongBiFunction<S, S> costs, ToLongFunction<S> estimate) {
		this.moves = moves;
		this.costs = costs;
		this.estimate = estimate;
	}

	// Each move costs 1.
	public AStar(Function<S, ? extends Iterable<S>> moves, ToLongFunction<S> estimate) { this(moves, (_, _) -> 1, estimate); }

	// Returns the cost, or -1 if the end is unreachable.
	public long process(S start, S target) { return process(start, target::equals); }
	public long process(S start, Predicate<S> endCondition) {
		best.clear();
		previous.clear();
		scanned = 0;
		end = null;
		PriorityQueue<Entry<S>> queue = new PriorityQueue<>(Comparator.comparingLong(Entry::estimation));
		best.put(start, 0L);
		queue.add(new Entry<>(start, 0, estimate.applyAsLong(start)));
		while (!queue.isEmpty()) {
			Entry<S> e = queue.poll();
			if (e.cost > best.get(e.state)) continue; // Obsolete entry
			scanned++;
			if (endCondition.test(e.state)) {
				end = e.state;
				return e.cost;
			}
			for (S s: moves.apply(e.state)) {
				long cost = e.cost + costs.applyAsLong(e.state, s);
				if (cost >= best.getOrDefault(s, Long.MAX_VALUE)) continue;
				best.put(s, cost);
				previous.put(s, e.state);
				queue.add(new Entry<>(s, cost, cost + estimate.applyAsLong(s)));
			}
		}
		return -1;
	}

	// Path of the last search. This includes the start and the end. Returns null if the end has not been reached.
	public List<S> shortestPath() {
		if (end == null) return null;
		List<S> path = new ArrayList<>();
		for (S s = end; s != null; s = previous.get(s)) path.add(s);
		Collections.reverse(path);
		return path;
	}
}
