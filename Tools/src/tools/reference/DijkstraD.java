package tools.reference;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// Dijkstra on an adjacency matrix with double weights.
// graph[a][b] is the weight of the link a -> b (> 0), or 0 if there is no link. Fill [b][a] too if it is symmetric.
// calc returns the distances from pos, Double.POSITIVE_INFINITY for unreachable nodes.
public class DijkstraD {
	private final int n;
	private final double[][] g;
	private int start;
	private int[] previous; // on the shortest path from start, -1 if none
	
	public DijkstraD(double[][] graph) {
		g = graph;
		n = graph.length;
	}

	public double[] calc(int pos) {
		double dist[] = new double[n];
		for (int i = 0; i < n; i++) dist[i] = Double.POSITIVE_INFINITY;
		dist[pos] = 0;
		start = pos;
		previous = new int[n];
		Arrays.fill(previous, -1);
		boolean[] set = new boolean[n];
		for (int i = 0; i < n - 1; i++) {
			double min = Double.POSITIVE_INFINITY;
			int u = -1;
			for (int v = 0; v < n; v++) {
				if (!set[v] && dist[v] < min) {
					min = dist[v];
					u = v;
				}
			}
			if (u == -1) break; // Remaining nodes are unreachable
			set[u] = true;
			for (int v = 0; v < n; v++)
				if (!set[v] && g[u][v] != 0 && dist[u] + g[u][v] < dist[v]) {
					dist[v] = dist[u] + g[u][v];
					previous[v] = u;
				}
		}
		return dist;
	}

	// Shortest path of the last calc(pos). This includes the start and the end. The order is pos -> end.
	// Returns null if end is unreachable.
	public List<Integer> shortestPath(int end) {
		if (end != start && previous[end] == -1) return null;
		List<Integer> path = new ArrayList<>();
		for (int i = end; i != -1; i = previous[i]) path.add(i);
		Collections.reverse(path);
		return path;
	}
}
