package tooltests.bfs;

import tools.bfs.BFS;
import tools.bfs.BFS2D;
import tools.bfs.BFS2DWExt;
import tools.bfs.BFS3D;
import tools.bfs.BFSGraph;
import tools.bfs.BFSMono;
import tools.bfs.BFSWGraph;
import tools.bfs.BFSWMono;
import tools.scanner.Scan;
import tools.structures.graph.WGraph;
import tools.structures.graph.node.Node;
import tools.structures.graph.node.WNode;
import tools.tuple.Pos;

// Regression test for the BFS fixes (batch 1 of the Tools bug hunt, December 2026).
// Input: a map, used by BFS and BFS2DWExt.
public class CGS_BFSFixes {
	public static void main(String[] args) {
		int[][] map = Scan.readMap(4);

		// BFS2DBase.shortestPath: paths available after a full diffusion, null for unreached cells.
		BFS bfs = new BFS(map);
		bfs.diffuse(0, 0);
		System.out.println("BFS full diffusion, path to (2,3): " + bfs.shortestPath(2, 3));
		System.out.println("BFS unreachable (3,4): " + bfs.shortestPath(3, 4));

		// BFS2D.reach: end condition (was a move condition).
		System.out.println("BFS2D reach: " + new BFS2D(new int[3][3]).reach(new Pos(0, 0), new Pos(2, 2)));

		// BFS2DWExt: cost of the end cell in turn, found false when unreachable.
		int[][] weights = { { 1, 5, 5, 5, 1 }, { 1, 1, 9, 1, 1 }, { 1, 1, 1, 1, 1 }, { 1, 1, 1, 1, 1 } };
		BFS2DWExt w = new BFS2DWExt(map, weights).setEnd(2, 3);
		w.diffuse(0, 0);
		System.out.println("BFS2DWExt cost to (2,3): " + w.turn + ", found=" + w.found);
		w = new BFS2DWExt(map, weights).setEnd(3, 4);
		w.diffuse(0, 0);
		System.out.println("BFS2DWExt to (3,4): found=" + w.found);

		// BFS3D: z dimension larger than x dimension.
		BFS3D b3 = new BFS3D(new int[2][2][5]);
		System.out.println("BFS3D 2x2x5 distance: " + b3.diffuse(0, 0, 0, 1, 0, 0, 4) + ", found=" + b3.found);

		// BFSGraph.move: forbid node 1 in 0-1-2 / 0-3-4-2.
		Node[] n = new Node[5];
		for (int i = 0; i < 5; i++) n[i] = new Node("g" + i);
		int[][] edges = { { 0, 1 }, { 1, 2 }, { 0, 3 }, { 3, 4 }, { 4, 2 } };
		for (int[] e : edges) { n[e[0]].links.add(n[e[1]]); n[e[1]].links.add(n[e[0]]); }
		BFSGraph bg = new BFSGraph();
		bg.move(() -> bg.n2 != n[1]).end(n[2]).diffuse(n[0]);
		System.out.println("BFSGraph avoiding g1: " + bg.shortestPath(n[2]).size() + " nodes");

		// BFSMono: end on a leaf.
		BFSMono m = new BFSMono(4);
		m.addDualLink(0, 1);
		m.addDualLink(1, 2);
		m.addDualLink(2, 3);
		System.out.println("BFSMono 0->3: " + m.diffuse(0, 3) + ", found=" + m.found + ", path=" + m.shortestPath(3));

		// BFSWMono and BFSWGraph: entering a node costs its weight.
		BFSWMono wm = new BFSWMono(4, new int[] { 0, 9, 1, 1 });
		wm.addDualLink(0, 1);
		wm.addDualLink(1, 3);
		wm.addDualLink(0, 2);
		wm.addDualLink(2, 3);
		System.out.println("BFSWMono 0->3: moves=" + wm.diffuse(0, 3) + ", cost=" + wm.weightSum + ", path=" + wm.shortestPath(3));
		for (int k = 0; k < 2; k++) { // Two graphs: node ids do not start at 0 for the second one.
			WNode s = new WNode(0), x = new WNode(1), e = new WNode(5);
			WGraph g = new WGraph(new WNode[] { s, x, e });
			g.dualLink(s, x);
			g.dualLink(x, e);
			BFSWGraph bw = new BFSWGraph(g);
			System.out.println("BFSWGraph graph " + k + " cost: " + bw.diffuse(s, e) + ", path length: " + bw.shortestPath(e).size());
		}
	}
}
