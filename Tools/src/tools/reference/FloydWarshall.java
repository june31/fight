package tools.reference;

import tools.collections.int32.L;

// Nouveau: Doit faire un exercice dessus
// Shortest paths between all the pairs of nodes, in n^3 (n up to ~500). Negative weights are allowed.
// graph[a][b] is the weight of the link a -> b, or 0 if there is no link (as in Dijkstra).
public class FloydWarshall {
	public static final long UNREACHABLE = Long.MAX_VALUE;

	public final long[][] dist;
	public boolean negativeCycle = false; // if true, the distances are meaningless
	private final int[][] next; // first step of the path, -1 if none

	public FloydWarshall(long[][] graph) {
		int n = graph.length;
		dist = new long[n][n];
		next = new int[n][n];
		for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) {
			boolean link = i != j && graph[i][j] != 0;
			dist[i][j] = i == j ? Math.min(0, graph[i][i]) : link ? graph[i][j] : UNREACHABLE;
			next[i][j] = link || i == j ? j : -1;
		}
		for (int k = 0; k < n && !negativeCycle; k++) {
			for (int i = 0; i < n; i++) {
				if (dist[i][k] == UNREACHABLE) continue;
				for (int j = 0; j < n; j++) {
					if (dist[k][j] == UNREACHABLE || dist[i][k] + dist[k][j] >= dist[i][j]) continue;
					dist[i][j] = dist[i][k] + dist[k][j];
					next[i][j] = next[i][k];
				}
			}
			for (int i = 0; i < n; i++) negativeCycle |= dist[i][i] < 0;
		}
	}

	// This includes the start and the end. Returns null if b is unreachable from a, or if there is a negative cycle.
	public L shortestPath(int a, int b) {
		if (negativeCycle || next[a][b] == -1) return null;
		L path = L.of(a);
		while (a != b) path.add(a = next[a][b]);
		return path;
	}
}
