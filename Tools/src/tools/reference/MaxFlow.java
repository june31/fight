package tools.reference;

import java.util.Arrays;

import tools.collections.int32.L;
import tools.collections.int64.Ll;

// Nouveau: Doit faire un exercice dessus
// Maximum flow from a source to a sink through links of limited capacity (Dinic). Also gives the minimum cut.
// Bipartite matching: source -> each left node -> compatible right nodes -> sink, with capacities of 1.
public class MaxFlow {
	private final int n;
	private final L[] links; // indexes of the links leaving each node
	private final L to = new L(); // link i^1 is the reverse of link i
	private final Ll left = new Ll(); // remaining capacities
	private final Ll capacities = new Ll();
	private final int[] level;
	private final int[] cursor;

	public MaxFlow(int nodeNb) {
		n = nodeNb;
		links = new L[n];
		for (int i = 0; i < n; i++) links[i] = new L();
		level = new int[n];
		cursor = new int[n];
	}

	// Return the id of the link, for flow(id).
	public int addSingle(int a, int b, long capacity) { return add(a, b, capacity, 0); }
	public int addDual(int a, int b, long capacity) { return add(a, b, capacity, capacity); }
	private int add(int a, int b, long capacity, long reverse) {
		int id = to.size();
		links[a].add(id);
		to.add(b);
		left.add(capacity);
		capacities.add(capacity);
		links[b].add(id + 1);
		to.add(a);
		left.add(reverse);
		capacities.add(reverse);
		return id;
	}

	// Can be called only once per network. source and sink shall be different.
	public long process(int source, int sink) {
		long total = 0;
		while (reach(source)[sink] >= 0) {
			Arrays.fill(cursor, 0);
			long f;
			while ((f = push(source, sink, Long.MAX_VALUE)) > 0) total += f;
		}
		return total;
	}

	// Flow in the link after process (negative if it goes from b to a in a dual link)
	public long flow(int id) { return capacities.get(id) - left.get(id); }

	// Nodes on the source side of the minimum cut, after process. The cut is made of the links leaving this side.
	public boolean[] minCut(int source) {
		boolean[] side = new boolean[n];
		reach(source);
		for (int i = 0; i < n; i++) side[i] = level[i] >= 0;
		return side;
	}

	private int[] reach(int source) {
		Arrays.fill(level, -1);
		level[source] = 0;
		L todo = L.of(source);
		for (int i = 0; i < todo.size(); i++) {
			int a = todo.get(i);
			for (int id: links[a]) if (left.get(id) > 0 && level[to.get(id)] < 0) {
				level[to.get(id)] = level[a] + 1;
				todo.add(to.get(id));
			}
		}
		return level;
	}

	private long push(int a, int sink, long max) {
		if (a == sink) return max;
		for (; cursor[a] < links[a].size(); cursor[a]++) {
			int id = links[a].get(cursor[a]);
			int b = to.get(id);
			if (left.get(id) <= 0 || level[b] != level[a] + 1) continue;
			long f = push(b, sink, Math.min(max, left.get(id)));
			if (f == 0) continue;
			left.set(id, left.get(id) - f);
			left.set(id ^ 1, left.get(id ^ 1) + f);
			return f;
		}
		return 0;
	}
}
