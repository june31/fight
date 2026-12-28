package tools.bfs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.BooleanSupplier;

import tools.structures.graph.WGraph;
import tools.structures.graph.node.WNode;

// Weighted BFS: entering a node costs its weight (shall be >= 0). The start node costs nothing.
// The end condition is tested on n2 when it gets its final (minimal) cost, available in turn.
// diffuse returns this cost, or -1 if the end condition is never met.
public final class BFSWLGraph {

	public final WGraph g;
	public boolean found;
	public int scanned; // includes start
	public WNode n1; // previous node on the path to n2
	public WNode n2;
	public long turn;

	private final Map<WNode, WNode> backTrack = new HashMap<>();

	private record Entry(WNode node, WNode from, long cost) {}

	public BFSWLGraph(WGraph graph) {
		g = graph;
	}

	public long diffuse(WNode s) { return diffuse(s, () -> false, () -> true); }
	public long diffuse(WNode s, WNode e) { return diffuse(s, () -> n2 == e, () -> true); }
	public long diffuse(WNode s, WNode e, BooleanSupplier moveCondition) { return diffuse(s, () -> n2 == e, moveCondition); }
	public long diffuse(WNode s, BooleanSupplier end)  { return diffuse(s, end, () -> true); }
	// moveCondition may use n1 (current node) and n2 (candidate node).
	public long diffuse(WNode s, BooleanSupplier end, BooleanSupplier moveCondition) {
		backTrack.clear();
		Set<WNode> settled = new HashSet<>();
		PriorityQueue<Entry> todo = new PriorityQueue<>(Comparator.comparingLong(Entry::cost));
		todo.add(new Entry(s, null, 0));
		found = true;
		scanned = 0;

		while (!todo.isEmpty()) {
			Entry e = todo.poll();
			if (!settled.add(e.node)) continue; // Already settled with a lower cost
			backTrack.put(e.node, e.from);
			scanned++;
			n1 = e.from;
			n2 = e.node;
			turn = e.cost;
			if (end.getAsBoolean()) return turn;
			WNode current = e.node;
			for (WNode n : current.links) {
				if (settled.contains(n)) continue;
				n1 = current;
				n2 = n;
				if (!moveCondition.getAsBoolean()) continue;
				todo.add(new Entry(n, current, e.cost + n.weight));
			}
		}
		found = false;
		return -1;
	}

	// This includes the start and the end. The order is start -> end.
	// Returns null if n has not been reached by the last diffusion.
	public List<WNode> shortestPath() { return shortestPath(n2); }
	public List<WNode> shortestPath(WNode n) {
		if (!backTrack.containsKey(n)) return null;
		List<WNode> track = new ArrayList<>();
		for (WNode p = n; p != null; p = backTrack.get(p)) track.add(p);
		Collections.reverse(track);
		return track;
	}
}
