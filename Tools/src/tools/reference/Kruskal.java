package tools.reference;

import java.util.Comparator;

import tools.collections.multi.Liil;
import tools.structures.graph.UnionFind;
import tools.tuple.IIL;

// Nouveau: Doit faire un exercice dessus
// Minimum spanning tree: cheapest set of links connecting all the nodes (0 to n-1).
// links: (node, node: weight), in any direction. Good for sparse graphs, see Prim for a matrix.
public class Kruskal {
	public final Liil tree = new Liil(); // chosen links
	public long total = 0;
	public final boolean connected; // if false, tree contains one tree per connected group

	public Kruskal(int n, Iterable<IIL> links) {
		Liil sorted = new Liil(links);
		sorted.sort(Comparator.comparingLong(e -> e.value));
		UnionFind uf = new UnionFind(n);
		for (IIL e: sorted) if (uf.union(e.line, e.col)) {
			tree.add(e);
			total += e.value;
		}
		connected = uf.groupNb <= 1;
	}
}
