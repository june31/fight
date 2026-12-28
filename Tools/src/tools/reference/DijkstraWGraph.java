package tools.reference;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import tools.structures.graph.WGraph;
import tools.structures.graph.node.WNode;

// Dijkstra on a node-weighted graph: leaving a node costs its weight (shall be >= 0).
// Note: BFSWGraph uses the other convention (entering a node costs its weight).
// Unreachable nodes are mapped to Integer.MAX_VALUE.
public class DijkstraWGraph {

	private record Entry(WNode node, int distance) {}

	private final WGraph g;
	private WNode start;
	private final Map<WNode, WNode> previous = new HashMap<>(); // on the shortest path from start

	public DijkstraWGraph(WGraph graph) {
		g = graph;
	}

	// Distances only. Use an instance to get the paths.
	public static Map<WNode, Integer> process(WGraph graph, WNode startNode) {
		return new DijkstraWGraph(graph).calc(startNode);
	}

	public Map<WNode, Integer> calc(WNode startNode) {
		start = startNode;
		previous.clear();
		Map<WNode, Integer> distances = new HashMap<>();
		for (WNode node : g.getNodes()) distances.put(node, Integer.MAX_VALUE);
		distances.put(startNode, 0);

		// Entries are immutable: a distance update adds a new entry, obsolete ones are skipped.
		PriorityQueue<Entry> queue = new PriorityQueue<>(Comparator.comparingInt(Entry::distance));
		Set<WNode> settledNodes = new HashSet<>();
		queue.add(new Entry(startNode, 0));

		while (!queue.isEmpty()) {
			Entry entry = queue.poll();
			WNode currentNode = entry.node();
			if (!settledNodes.add(currentNode)) continue;
			for (WNode neighbor : currentNode.links) {
				if (settledNodes.contains(neighbor)) continue;
				int newDistance = entry.distance() + currentNode.weight;
				if (newDistance < distances.getOrDefault(neighbor, Integer.MAX_VALUE)) {
					distances.put(neighbor, newDistance);
					previous.put(neighbor, currentNode);
					queue.add(new Entry(neighbor, newDistance));
				}
			}
		}
		return distances;
	}

	// Shortest path of the last calc(startNode). This includes the start and the end. The order is start -> end.
	// Returns null if end is unreachable.
	public List<WNode> shortestPath(WNode end) {
		if (end != start && !previous.containsKey(end)) return null;
		List<WNode> path = new ArrayList<>();
		for (WNode node = end; node != null; node = previous.get(node)) path.add(node);
		Collections.reverse(path);
		return path;
	}
}
