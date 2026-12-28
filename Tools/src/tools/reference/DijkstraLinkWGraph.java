package tools.reference;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

import tools.collections.node.Ln;
import tools.structures.graph.LinkWGraph;
import tools.structures.graph.node.Node;

// Nouveau: Doit faire un exercice dessus
// Dijkstra with weights on the links (shall be >= 0). Fast on sparse graphs, unlike Dijkstra (matrix).
public class DijkstraLinkWGraph {
	private record Entry(Node node, long distance) {}

	private final LinkWGraph g;
	private final Map<Node, Node> previous = new HashMap<>(); // on the shortest path from start
	private Map<Node, Long> distances = new HashMap<>();

	public DijkstraLinkWGraph(LinkWGraph graph) { g = graph; }

	// Returns the distances from start. Unreachable nodes are not in the map.
	public Map<Node, Long> calc(Node start) {
		previous.clear();
		distances = new HashMap<>();
		distances.put(start, 0L);
		PriorityQueue<Entry> queue = new PriorityQueue<>(Comparator.comparingLong(Entry::distance));
		queue.add(new Entry(start, 0));
		while (!queue.isEmpty()) {
			Entry e = queue.poll();
			if (e.distance > distances.get(e.node)) continue; // Obsolete entry
			for (Map.Entry<Node, Long> link: g.links(e.node).entrySet()) {
				Node n = link.getKey();
				long d = e.distance + link.getValue();
				if (d >= distances.getOrDefault(n, Long.MAX_VALUE)) continue;
				distances.put(n, d);
				previous.put(n, e.node);
				queue.add(new Entry(n, d));
			}
		}
		return distances;
	}

	// Shortest path of the last calc(start). This includes the start and the end. The order is start -> end.
	// Returns null if end is unreachable.
	public Ln shortestPath(Node end) {
		if (!distances.containsKey(end)) return null;
		Ln path = new Ln();
		for (Node n = end; n != null; n = previous.get(n)) path.add(n);
		Collections.reverse(path);
		return path;
	}
}
