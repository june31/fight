package tools.structures.graph;

import java.util.Collection;
import java.util.TreeMap;

import tools.collections.int32.L;

// Nouveau: Doit faire un exercice dessus
// Union-Find (disjoint sets) on the elements 0 to n-1: are two elements in the same group, when links are added one by one?
// Nearly constant time per call.
public class UnionFind {
	private final int[] parent; // -size for the root of a group
	public int groupNb;

	public UnionFind(int n) {
		parent = new int[n];
		for (int i = 0; i < n; i++) parent[i] = -1;
		groupNb = n;
	}

	// Representative of the group of a
	public int find(int a) {
		while (parent[a] >= 0) {
			if (parent[parent[a]] >= 0) parent[a] = parent[parent[a]]; // Path halving
			a = parent[a];
		}
		return a;
	}

	// Merges two groups. Returns false if a and b were already in the same one (the link a-b closes a cycle).
	public boolean union(int a, int b) {
		a = find(a);
		b = find(b);
		if (a == b) return false;
		if (parent[a] > parent[b]) { int t = a; a = b; b = t; }
		parent[a] += parent[b];
		parent[b] = a;
		groupNb--;
		return true;
	}

	public boolean same(int a, int b) { return find(a) == find(b); }

	// Size of the group of a
	public int size(int a) { return -parent[find(a)]; }

	public Collection<L> groups() {
		TreeMap<Integer, L> m = new TreeMap<>();
		for (int i = 0; i < parent.length; i++) m.computeIfAbsent(find(i), _ -> new L()).add(i);
		return m.values();
	}
}
