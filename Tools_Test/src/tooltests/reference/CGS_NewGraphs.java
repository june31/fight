package tooltests.reference;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import tools.collections.int32.L;
import tools.collections.multi.LLi;
import tools.collections.multi.Liil;
import tools.collections.node.Ln;
import tools.math.Dist;
import tools.reference.AStar;
import tools.reference.DijkstraLinkWGraph;
import tools.reference.FloydWarshall;
import tools.reference.Kruskal;
import tools.reference.MaxFlow;
import tools.reference.Prim;
import tools.reference.StronglyConnected;
import tools.reference.TopoSort;
import tools.scanner.Scan;
import tools.structures.graph.LinkWGraph;
import tools.structures.graph.UnionFind;
import tools.structures.graph.node.Node;
import tools.tuple.IIL;
import tools.tuple.Pos;

// Usage and comparison with exhaustive searches. Input: number of random graphs.
public class CGS_NewGraphs {
	public static void main(String[] args) {
		int nb = Scan.readInt();

		UnionFind uf = new UnionFind(5);
		System.out.println("UnionFind: " + uf.union(0, 1) + " " + uf.union(3, 4) + " " + uf.union(1, 0) + " " + uf.groupNb + " " + uf.size(4) + " " + uf.groups());

		Node a = new Node("a"), b = new Node("b"), c = new Node("c"), d = new Node("d");
		LinkWGraph g = new LinkWGraph();
		g.dualLink(a, b, 10);
		g.dualLink(a, c, 3);
		g.dualLink(c, b, 4);
		DijkstraLinkWGraph dij = new DijkstraLinkWGraph(g);
		System.out.println("DijkstraLinkWGraph: " + dij.calc(a).get(b) + " " + names(dij.shortestPath(b)) + " " + dij.shortestPath(d));
		g.dualCut(a, c);
		System.out.println("After a cut: " + dij.calc(a).get(b) + " " + names(dij.shortestPath(b)));

		Liil links = Liil.of(new IIL(0, 1, 5), new IIL(1, 2, 1), new IIL(2, 0, 2), new IIL(2, 3, 7));
		Kruskal kr = new Kruskal(4, links);
		System.out.println("Kruskal: " + kr.total + " " + kr.tree + " " + kr.connected);

		Node wake = new Node("wake"), dress = new Node("dress"), go = new Node("go");
		wake.links.add(dress);
		wake.links.add(go);
		dress.links.add(go);
		System.out.println("TopoSort: " + names(TopoSort.sort(Ln.of(go, dress, wake), n -> n.links)));
		LLi cycle = LLi.of(L.of(1), L.of(2), L.of(0), L.of(0));
		System.out.println("Cycle: " + TopoSort.sort(L.rangeExc(4), cycle::get) + " StronglyConnected: " + StronglyConnected.find(L.rangeExc(4), cycle::get));

		MaxFlow mf = new MaxFlow(4);
		int id = mf.addSingle(0, 1, 3);
		mf.addSingle(0, 2, 2);
		mf.addSingle(1, 2, 5);
		mf.addSingle(1, 3, 2);
		mf.addSingle(2, 3, 3);
		System.out.println("MaxFlow: " + mf.process(0, 3) + " " + mf.flow(id));

		Pos end = new Pos(0, 9);
		AStar<Pos> as = new AStar<>(p -> List.of(p.up(), p.down(), p.left(), p.right()), p -> Dist.manh(p, end));
		System.out.println("AStar: " + as.process(new Pos(0, 0), end) + " " + as.shortestPath().size() + " scanned " + as.scanned);

		Random r = new Random(1);
		int diff = 0;
		for (int t = 0; t < nb; t++) {
			int n = 1 + r.nextInt(6);
			long[][] w = new long[n][n], sym = new long[n][n];
			LLi adj = new LLi();
			Ln nodes = Ln.range0(n);
			LinkWGraph lg = new LinkWGraph();
			MaxFlow flow = new MaxFlow(n);
			Liil edges = new Liil();
			for (int i = 0; i < n; i++) {
				adj.add(new L());
				for (int j = 0; j < n; j++) if (i != j && r.nextInt(3) == 0) {
					w[i][j] = 1 + r.nextInt(9);
					adj.get(i).add(j);
					lg.singleLink(nodes.get(i), nodes.get(j), w[i][j]);
					flow.addSingle(i, j, w[i][j]);
				}
				for (int j = 0; j < i; j++) if (r.nextInt(2) == 0) {
					sym[i][j] = sym[j][i] = 1 + r.nextInt(9);
					edges.add(new IIL(i, j, sym[i][j]));
				}
			}

			// Shortest paths
			FloydWarshall fw = new FloydWarshall(w);
			DijkstraLinkWGraph dl = new DijkstraLinkWGraph(lg);
			for (int i = 0; i < n; i++) {
				long[] ref = bellman(w, i);
				var dist = dl.calc(nodes.get(i));
				for (int j = 0; j < n; j++) {
					int to = j;
					if (fw.dist[i][j] != ref[j] || dist.getOrDefault(nodes.get(j), Long.MAX_VALUE) != ref[j]) diff++;
					long cost = new AStar<Integer>(adj::get, (x, y) -> w[x][y], x -> bellman(w, x)[to] == Long.MAX_VALUE ? 0 : bellman(w, x)[to] / 2).process(i, to);
					if (cost != (ref[j] == Long.MAX_VALUE ? -1 : ref[j])) diff++;
					L path = fw.shortestPath(i, j);
					Ln path2 = dl.shortestPath(nodes.get(j));
					if ((path == null) != (cost < 0) || (path2 == null) != (cost < 0)) diff++;
					if (path == null || path2 == null) continue;
					long s1 = 0, s2 = 0;
					for (int k = 1; k < path.size(); k++) s1 += w[path.get(k - 1)][path.get(k)];
					for (int k = 1; k < path2.size(); k++) s2 += lg.weight(path2.get(k - 1), path2.get(k));
					if (s1 != cost || s2 != cost) diff++;
				}
			}

			// Spanning trees: all the subsets of links
			long best = Long.MAX_VALUE;
			for (int m = 0; m < 1 << edges.size(); m++) {
				if (Integer.bitCount(m) != n - 1) continue;
				UnionFind u = new UnionFind(n);
				long sum = 0;
				for (int k = 0; k < edges.size(); k++) if ((m >> k & 1) != 0) {
					u.union(edges.get(k).line, edges.get(k).col);
					sum += edges.get(k).value;
				}
				if (u.groupNb == 1) best = Math.min(best, sum);
			}
			Kruskal k1 = new Kruskal(n, edges);
			Prim p1 = new Prim(sym);
			if (k1.connected != (best != Long.MAX_VALUE) || p1.connected != k1.connected || p1.total != k1.total || p1.tree.size() != k1.tree.size()) diff++;
			if (k1.connected && k1.total != best) diff++;

			// Topological sort and components: a node belongs to a cycle if it reaches itself
			boolean cyclic = false;
			for (int i = 0; i < n; i++) for (int j = 0; j < i; j++) cyclic |= fw.dist[i][j] != Long.MAX_VALUE && fw.dist[j][i] != Long.MAX_VALUE;
			List<Integer> topo = TopoSort.sort(L.rangeExc(n), adj::get);
			if (cyclic != (topo == null)) diff++;
			if (topo != null) for (int i = 0; i < n; i++) for (int j: adj.get(i)) if (topo.indexOf(i) > topo.indexOf(j)) diff++;
			int[] group = new int[n];
			int num = 0, count = 0;
			for (var x: StronglyConnected.find(L.rangeExc(n), adj::get)) {
				num++;
				for (int i: x) { group[i] = num; count++; }
			}
			if (count != n) diff++;
			for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) {
				if ((group[i] == group[j]) != (fw.dist[i][j] != Long.MAX_VALUE && fw.dist[j][i] != Long.MAX_VALUE)) diff++;
				if (w[i][j] != 0 && group[i] > group[j]) diff++;
			}

			// Maximum flow = minimum cut
			if (n > 1) {
				long cut = Long.MAX_VALUE;
				for (int m = 0; m < 1 << n; m++) if ((m & 1) == 1 && (m >> n - 1 & 1) == 0) cut = Math.min(cut, cut(w, m));
				long f = flow.process(0, n - 1);
				boolean[] side = flow.minCut(0);
				int m = 0;
				for (int i = 0; i < n; i++) if (side[i]) m |= 1 << i;
				if (f != cut || cut(w, m) != cut) diff++;
			}
		}
		System.out.println("random: differences=" + diff);

		// Negative weights, and long paths
		System.out.println("Negative: " + new FloydWarshall(new long[][] { { 0, 5, 2 }, { 0, 0, 0 }, { 0, -4, 0 } }).dist[0][1]
				+ " " + new FloydWarshall(new long[][] { { 0, 1 }, { -2, 0 } }).negativeCycle);
		System.out.println("Long path: " + StronglyConnected.find(L.rangeExc(200000), i -> i < 199999 ? L.of(i + 1) : new L()).size());
	}

	private static long cut(long[][] w, int side) {
		long s = 0;
		for (int i = 0; i < w.length; i++) for (int j = 0; j < w.length; j++) if ((side >> i & 1) == 1 && (side >> j & 1) == 0) s += w[i][j];
		return s;
	}

	private static long[] bellman(long[][] w, int start) {
		long[] d = new long[w.length];
		for (int i = 0; i < d.length; i++) d[i] = i == start ? 0 : Long.MAX_VALUE;
		for (int k = 0; k < d.length; k++) for (int i = 0; i < d.length; i++) for (int j = 0; j < d.length; j++)
			if (d[i] != Long.MAX_VALUE && w[i][j] != 0) d[j] = Math.min(d[j], d[i] + w[i][j]);
		return d;
	}

	private static List<String> names(List<Node> nodes) {
		List<String> l = new ArrayList<>();
		for (Node n: nodes) l.add(n.name);
		return l;
	}
}
