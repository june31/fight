package tooltests.reference;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import tools.reference.Dijkstra;
import tools.reference.DijkstraD;
import tools.reference.DijkstraL;
import tools.scanner.Scan;

// Matrix Dijkstras: unreachable nodes, large or fractional weights, shortest paths. Input: number of random graphs.
public class CGS_DijkstraTypes {
	public static void main(String[] args) {
		int nb = Scan.readInt();
		long m = Integer.MAX_VALUE;
		// Distances equal to, then above Integer.MAX_VALUE. Nodes 3 and 4 are unreachable.
		long[][] gl = { { 0, m, 0, 0, 0 }, { m, 0, m, 0, 0 }, { 0, m, 0, 0, 0 }, { 0, 0, 0, 0, 0 }, { 0, 0, 0, 0, 0 } };
		DijkstraL d = new DijkstraL(gl);
		System.out.println("DijkstraL: " + Arrays.toString(d.calc(0)));
		System.out.println("paths: " + d.shortestPath(2) + " " + d.shortestPath(0) + " " + d.shortestPath(3));
		d.calc(2);
		System.out.println("paths from 2: " + d.shortestPath(0) + " " + d.shortestPath(4));
		double[][] gd = { { 0, 0.5, 2, 0, 0 }, { 0.5, 0, 0.25, 0, 0 }, { 2, 0.25, 0, 0, 0 }, { 0, 0, 0, 0, 0 }, { 0, 0, 0, 0, 0 } };
		System.out.println("DijkstraDouble: " + Arrays.toString(new DijkstraD(gd).calc(0)));

		// Comparison with Floyd-Warshall. Multiples of 0.25 are exact in double.
		Random r = new Random(1);
		int diff = 0;
		for (int t = 0; t < nb; t++) {
			int n = 1 + r.nextInt(8);
			long[][] a = new long[n][n], f = new long[n][n];
			double[][] b = new double[n][n];
			int[][] c = new int[n][n];
			for (int i = 0; i < n; i++) for (int j = 0; j < i; j++) if (r.nextInt(3) == 0) {
				int w = 1 + r.nextInt(20);
				a[i][j] = a[j][i] = w * 1_000_000_000L;
				b[i][j] = b[j][i] = w * 0.25;
				c[i][j] = c[j][i] = w;
			}
			for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) f[i][j] = i == j ? 0 : a[i][j] == 0 ? Long.MAX_VALUE / 4 : a[i][j];
			for (int k = 0; k < n; k++) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) f[i][j] = Math.min(f[i][j], f[i][k] + f[k][j]);
			for (int s = 0; s < n; s++) {
				DijkstraL xl = new DijkstraL(a);
				DijkstraD xd = new DijkstraD(b);
				Dijkstra xi = new Dijkstra(c);
				long[] dl = xl.calc(s);
				double[] dd = xd.calc(s);
				int[] di = xi.calc(s);
				for (int i = 0; i < n; i++) {
					boolean no = f[s][i] >= Long.MAX_VALUE / 4;
					if (dl[i] != (no ? Long.MAX_VALUE : f[s][i])) diff++;
					if (dd[i] != (no ? Double.POSITIVE_INFINITY : f[s][i] / 1_000_000_000L * 0.25)) diff++;
					if (di[i] != (no ? Integer.MAX_VALUE : f[s][i] / 1_000_000_000L)) diff++;
					long expected = no ? -1 : f[s][i] / 1_000_000_000L;
					if (length(xl.shortestPath(i), c, s, i) != expected) diff++;
					if (length(xd.shortestPath(i), c, s, i) != expected) diff++;
					if (length(xi.shortestPath(i), c, s, i) != expected) diff++;
				}
			}
		}
		System.out.println("random: differences=" + diff);
	}

	// Length of a path, -1 if null, -2 if invalid.
	static long length(List<Integer> path, int[][] g, int start, int end) {
		if (path == null) return -1;
		if (path.get(0) != start || path.get(path.size() - 1) != end) return -2;
		long sum = 0;
		for (int i = 1; i < path.size(); i++) {
			int w = g[path.get(i - 1)][path.get(i)];
			if (w == 0) return -2;
			sum += w;
		}
		return sum;
	}
}
