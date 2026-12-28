package tools.structures.graph;

import java.util.HashMap;
import java.util.Map;

import tools.structures.graph.node.Node;

// Nouveau: Doit faire un exercice dessus
// Weights on the links between nodes (WGraph has them on the nodes). See DijkstraLinkWGraph for the shortest paths.
// Node.links is filled too: everything that works on Node (BFSGraph...) can still be used.
public class LinkWGraph {
	private final Map<Node, Map<Node, Long>> weights = new HashMap<>();

	public void singleLink(Node from, Node to, long weight) {
		if (weights.computeIfAbsent(from, _ -> new HashMap<>()).put(to, weight) != null) return; // Only the weight has changed
		if (!from.links.contains(to)) from.links.add(to);
		if (!to.parents.contains(from)) to.parents.add(from);
	}

	public void dualLink(Node a, Node b, long weight) {
		put(a, b, weight);
		put(b, a, weight);
	}

	private void put(Node from, Node to, long weight) {
		weights.computeIfAbsent(from, _ -> new HashMap<>()).put(to, weight);
		if (!from.links.contains(to)) from.links.add(to);
	}

	public void singleCut(Node from, Node to) {
		if (weights.containsKey(from)) weights.get(from).remove(to);
		from.links.remove(to);
		to.parents.remove(from);
	}

	public void dualCut(Node a, Node b) {
		singleCut(a, b);
		singleCut(b, a);
	}

	public boolean linked(Node from, Node to) { return weights.containsKey(from) && weights.get(from).containsKey(to); }

	// The link shall exist.
	public long weight(Node from, Node to) { return weights.get(from).get(to); }

	// Neighbors of a node, with the weight of the links
	public Map<Node, Long> links(Node from) { return weights.getOrDefault(from, Map.of()); }
}
