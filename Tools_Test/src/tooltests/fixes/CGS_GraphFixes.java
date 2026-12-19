package tooltests.fixes;

import java.util.Arrays;
import java.util.Map;

import tools.collections.link.LLink;
import tools.collections.node.Ln;
import tools.reference.Dijkstra;
import tools.reference.DijkstraWGraph;
import tools.structures.graph.WGraph;
import tools.structures.graph.link.Link;
import tools.structures.graph.node.Node;
import tools.structures.graph.node.WNode;

// Regression test for batch 2 of the Tools bug hunt (graphs and reference algorithms).
public class CGS_GraphFixes {
	public static void main(String[] args) {
		// Dijkstra: unreachable nodes (crashed with 2 of them).
		int[][] g = { { 0, 3, 0, 0 }, { 3, 0, 0, 0 }, { 0, 0, 0, 1 }, { 0, 0, 1, 0 } };
		System.out.println("Dijkstra: " + Arrays.toString(new Dijkstra(g).calc(0)));

		// DijkstraWGraph: leaving a node costs its weight. 0 -> 1 -> 3 costs 1 + 1, 0 -> 2 -> 3 costs 1 + 5.
		WNode[] n = { new WNode(1), new WNode(1), new WNode(5), new WNode(0) };
		WGraph wg = new WGraph(n);
		wg.dualLink(n[0], n[1]);
		wg.dualLink(n[1], n[3]);
		wg.dualLink(n[0], n[2]);
		wg.dualLink(n[2], n[3]);
		Map<WNode, Integer> d = DijkstraWGraph.process(wg, n[0]);
		System.out.println("DijkstraWGraph: " + d.get(n[0]) + " " + d.get(n[1]) + " " + d.get(n[2]) + " " + d.get(n[3]));

		// Node: an unnamed node shall not hijack the name of an existing node.
		Node named = Node.get("x" + Node.count);
		Node copy = named.copyWithoutLinks();
		System.out.println("Node registry kept: " + (Node.get(named.name) == named) + ", copy distinct: " + (copy != named));

		// Ln.removeLinksSingle: removes both directions of single links.
		Node a = new Node("ra"), b = new Node("rb");
		Ln graph = Ln.of(a, b);
		graph.addLinkSingle(a, b);
		LLink lk = new LLink();
		lk.add(new Link(a, b));
		graph.removeLinksSingle(lk);
		System.out.println("removeLinksSingle: links=" + a.links.size() + " parents=" + b.parents.size());
	}
}
