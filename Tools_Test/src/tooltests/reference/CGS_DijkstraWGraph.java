package tooltests.reference;

import java.util.List;
import java.util.Map;
import java.util.Random;

import tools.reference.DijkstraWGraph;
import tools.scanner.Scan;
import tools.structures.graph.WGraph;
import tools.structures.graph.node.WNode;

// DijkstraWGraph: distances and shortest paths. Input: number of random graphs.
public class CGS_DijkstraWGraph {
	public static void main(String[] args) {
		int nb = Scan.readInt();
		// Leaving a node costs its weight: 0 -> 1 -> 3 costs 1 + 9, 0 -> 2 -> 3 costs 1 + 5. Node 4 is unreachable.
		WNode[] n = { new WNode(1), new WNode(9), new WNode(5), new WNode(100), new WNode(1) };
		WGraph g = new WGraph(n);
		g.dualLink(n[0], n[1]);
		g.dualLink(n[1], n[3]);
		g.dualLink(n[0], n[2]);
		g.dualLink(n[2], n[3]);
		DijkstraWGraph d = new DijkstraWGraph(g);
		System.out.println("distance: " + d.calc(n[0]).get(n[3]));
		System.out.println("paths: " + d.shortestPath(n[3]) + " " + d.shortestPath(n[0]) + " " + d.shortestPath(n[4]));
		d.calc(n[3]);
		System.out.println("from 3: " + d.shortestPath(n[0]) + " " + d.shortestPath(n[4]));

		// Comparison with Floyd-Warshall, on directed graphs.
		Random r = new Random(1);
		long no = Integer.MAX_VALUE;
		int diff = 0;
		for (int t = 0; t < nb; t++) {
			int s = 1 + r.nextInt(8);
			WNode[] v = new WNode[s];
			for (int i = 0; i < s; i++) v[i] = new WNode(r.nextInt(10));
			g = new WGraph(v);
			long[][] f = new long[s][s];
			for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) {
				f[i][j] = i == j ? 0 : no;
				if (i != j && r.nextInt(4) == 0) {
					g.singleLink(v[i], v[j]);
					f[i][j] = v[i].weight;
				}
			}
			for (int k = 0; k < s; k++) for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) f[i][j] = Math.min(f[i][j], f[i][k] + f[k][j]);
			d = new DijkstraWGraph(g);
			for (int i = 0; i < s; i++) {
				Map<WNode, Integer> m = d.calc(v[i]);
				if (!m.equals(DijkstraWGraph.process(g, v[i]))) diff++;
				for (int j = 0; j < s; j++) {
					if (m.get(v[j]) != f[i][j]) diff++;
					if (length(d.shortestPath(v[j]), v[i], v[j]) != (f[i][j] == no ? -1 : f[i][j])) diff++;
				}
			}
		}
		System.out.println("random: differences=" + diff);
	}

	// Length of a path, -1 if null, -2 if invalid.
	static long length(List<WNode> path, WNode start, WNode end) {
		if (path == null) return -1;
		if (path.get(0) != start || path.get(path.size() - 1) != end) return -2;
		long sum = 0;
		for (int i = 1; i < path.size(); i++) {
			if (!path.get(i - 1).links.contains(path.get(i))) return -2;
			sum += path.get(i - 1).weight;
		}
		return sum;
	}
}
