package tools.reference;

import java.util.Arrays;

import tools.collections.multi.Liil;
import tools.tuple.IIL;

// Nouveau: Doit faire un exercice dessus
// Minimum spanning tree: cheapest set of links connecting all the nodes. Same result as Kruskal, for dense graphs (n^2).
// graph[a][b] = graph[b][a] is the weight of the link, or 0 if there is no link (as in Dijkstra).
public class Prim {
	public final Liil tree = new Liil(); // chosen links
	public long total = 0;
	public final boolean connected; // if false, tree contains one tree per connected group

	public Prim(long[][] graph) {
		int n = graph.length;
		int groups = 0;
		long[] cost = new long[n]; // cheapest link to the tree
		int[] from = new int[n];
		boolean[] linked = new boolean[n];
		Arrays.fill(from, -1);
		for (int i = 0; i < n; i++) {
			int u = -1;
			for (int v = 0; v < n; v++) if (!linked[v] && from[v] >= 0 && (u == -1 || cost[v] < cost[u])) u = v;
			if (u == -1) { // Starts a new group
				u = 0;
				while (linked[u]) u++;
				groups++;
			} else {
				tree.add(new IIL(from[u], u, cost[u]));
				total += cost[u];
			}
			linked[u] = true;
			for (int v = 0; v < n; v++) if (!linked[v] && graph[u][v] != 0 && (from[v] < 0 || graph[u][v] < cost[v])) {
				cost[v] = graph[u][v];
				from[v] = u;
			}
		}
		connected = groups <= 1;
	}
}
