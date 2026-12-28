package tooltests.fixes;

import java.util.Arrays;
import java.util.List;

import tools.bfs.BFS;
import tools.bfs.BFS2D;
import tools.bfs.BFSW;
import tools.bfs.util.BFS2DHelper;
import tools.board.DepthBoard;
import tools.collections.bool.Lb;
import tools.collections.character.Lc;
import tools.collections.int32.L;
import tools.collections.map.Moi;
import tools.collections.node.Ln;
import tools.collections.pos.Lp;
import tools.dfs.DFSInts;
import tools.dfs.DFSMap;
import tools.enumeration.any.MixAny;
import tools.enumeration.combinations.BoolCombinations;
import tools.enumeration.combinations.IntArrangements0;
import tools.enumeration.combinations.IntCombinations0;
import tools.mapper.MapLb;
import tools.math.Num;
import tools.math.Vec;
import tools.math.list.NumL;
import tools.output.Out;
import tools.reference.Marienbad;
import tools.scanner.Scan;
import tools.scanner.list.ScanMsi;
import tools.strings.Hex;
import tools.strings.S;
import tools.structures.graph.node.Node;
import tools.structures.interval.IntervalContinuousFlatSet;
import tools.structures.interval.IntervalDiscreteFlatSet;
import tools.tables.Table;
import tools.tuple.LL;
import tools.tuple.Pos;
import tools.voronoi.Voronoi2D;
import tools.voronoi.VoronoiGraph;
import tools.voronoi.model.VorMode;

// Regression test for the global review of Tools.
public class CGS_ReviewFixes {
	public static class Counter extends DepthBoard<Counter> {
		public int sum;
		public int[] getCommands() { return depth < 3 ? new int[] { 3, 1 } : null; }
		public int process(int c) { sum += c; depth++; return sum; }
		public void copyTo(Counter o) { o.sum = sum; }
	}

	public static void main(String[] args) {
		// Input
		System.out.println("Map with a longer line: " + Arrays.deepToString(Scan.readMapInt()));
		System.out.println("ScanMsi.readRaw: " + ScanMsi.readRaw());
		try { Scan.readString(); } catch (Error e) { System.out.println(e.getMessage()); }

		// Lists
		System.out.println("subbed with a step: " + Lp.of(new Pos(0, 0), new Pos(0, 1), new Pos(0, 2), new Pos(0, 3)).subbed(0, 4, 2));
		System.out.println("Lc min/max: " + Lc.of('d', 'b', 'c').min() + Lc.of('d', 'b', 'c').max());
		System.out.println("mean: " + L.of(Integer.MAX_VALUE, Integer.MAX_VALUE).mean());
		Node a = new Node("a"), b = new Node("b");
		System.out.println("Ln.countAll: " + Ln.of(b, a, b).countAll().values());
		Moi<String> moi = new Moi<>();
		moi.dec("x");
		System.out.println("Moi.dec: " + moi);
		System.out.println("MapLb: " + MapLb.toL(MapLb.fromL(L.of(5, 2, 7), 3), 3) + " " + MapLb.toL(new Lb("1"), 3));

		// Maths and strings
		System.out.println("gcd: " + Num.gcd(4, -6) + " powMod: " + Num.powMod(1L << 61, 3, (1L << 62) - 57) + " " + Num.powMod(5, 0, 1));
		System.out.println("round: " + Num.round(3, 0, 0) + " " + Num.round(3.14159, 0, 2) + " floor: " + Num.floor(3.7, 0, 0));
		System.out.println("Cross product: " + Vec.mul(new Pos(0, 0), new Pos(1, 2), new Pos(0, 0), new Pos(2, 4)));
		System.out.println("Fibonacci: " + NumL.findFiboTo(Integer.MAX_VALUE).last());
		System.out.println("Hex: " + Hex.toInt(Hex.toHexUpCase(-5)) + " " + Hex.toLong("-ff") + " S.s: " + S.s(-5, 4) + " LL: " + new LL("1, 2"));
		Out.space(1); Out.spaceln(2); Out.space(3); Out.spaceln(4); Out.flush();

		// Tables
		int[][] map = Table.toMap(new String[] { "ba", "abc" });
		System.out.println("findAndSort: " + Arrays.toString(Table.findAndSort(map, x -> x > 0)));
		System.out.println("retainFromValues: " + Arrays.toString(Table.retainFromValues(new Object[] { 1, "a", 2 }, x -> !x.equals(1))));

		// Enumerations
		System.out.println("Counts: " + count(new IntArrangements0(25, 2)) + " " + count(new IntArrangements0(2, 3)) + " " + count(new IntCombinations0(40, 2)) + " " + count(new IntCombinations0(2, 3)) + " " + count(new BoolCombinations(38, 2)));
		var any = new MixAny<>(List.of(1, 2, 3));
		int nested = 0;
		for (var _: any) nested += count(any);
		System.out.println("Nested loops on MixAny: " + nested);

		// Intervals
		IntervalDiscreteFlatSet d = new IntervalDiscreteFlatSet();
		System.out.println("add: " + d.add(new LL(5, 6)) + d.add(new LL(5, 9)) + d.add(new LL(6, 7)) + " " + d);
		d.intersect(new LL(6, Long.MAX_VALUE));
		System.out.println("intersect: " + d);
		System.out.println("addAndExtract: " + d.addAndExtract(0, Long.MAX_VALUE) + " " + d + " " + d.intersects(3, 4));
		IntervalContinuousFlatSet c = new IntervalContinuousFlatSet();
		c.add(0, 10);
		System.out.println("Continuous addAndExtract: " + c.addAndExtract(4, 6) + " " + c.addAndExtract(8, 12) + " " + c.min() + " " + c.max());

		// Games
		System.out.println("Marienbad: " + Marienbad.solve(L.of(1, 0, 1)));

		// DFS
		DFSInts<Counter> ints = new DFSInts<>(Counter::new);
		ints.process();
		System.out.println("DFSInts: " + ints.best + " " + ints.bestBoard.sum);
		DFSMap dfs = new DFSMap(new int[][] { { 1, 2, 3 }, { 9, '#', 4 } }).addScore(x -> x.v1).setEnd(x -> x.v2 == 4);
		System.out.println("DFSMap: " + dfs.start(new Pos(0, 1)) + " " + dfs.bestPath);

		// BFS
		int[][] row = new int[1][7];
		BFS bfs = new BFS(row).setCyclic(true, false).setPossibleMoves(x -> List.of(() -> x.c2 += 3));
		System.out.println("Cyclic BFS: " + bfs.diffuse(0, 0).shortestPath(0, 5));
		BFSW bfsw = new BFSW(row, (_, _) -> 1, 1).setCyclic(true, false);
		System.out.println("Cyclic BFSW: " + bfsw.diffuse(0, 0).shortestPath(0, 5) + " visited " + bfsw.visited.size());
		System.out.println("BFSW with BFS2DHelper: " + new BFSW(new int[4][4], (_, _) -> 1, 1).setPossibleMoves(BFS2DHelper.dir8()).diffuse(0, 0).shortestPath(3, 3).size());
		int[][] tree = new int[255][255];
		tree(tree, 127, 127, 64);
		int cells = 0;
		for (int[] t: tree) for (int x: t) cells += x;
		System.out.println("BFS2D with a large frontier: " + (new BFS2D(tree).move(1).diffuse(127, 127).scanned == cells));

		// Voronoi
		Voronoi2D v = new Voronoi2D(new int[1][5]);
		v.diffuse(new Pos[] { new Pos(0, 0), new Pos(0, 4) }, VorMode.SEQUENTIAL);
		System.out.println("Voronoi2D SEQUENTIAL: " + Arrays.toString(v.ownerTable[0]) + " " + Arrays.toString(v.areas));
		v.diffuse(new Pos[] { new Pos(0, 0), new Pos(0, 4) }, () -> v.v2 == 0, VorMode.SYNC_BLOCK);
		System.out.println("Voronoi2D SYNC_BLOCK: " + Arrays.toString(v.ownerTable[0]) + " " + Arrays.toString(v.areas));
		Node e = new Node("e"), f = new Node("f"), g = new Node("g");
		e.links.add(a);
		e.links.add(b);
		a.links.add(f);
		b.links.add(f);
		VoronoiGraph vg = new VoronoiGraph();
		vg.diffuse(List.of(e, g), false);
		System.out.println("VoronoiGraph: " + vg.nodeOwners.get(f) + " " + Arrays.toString(vg.areas) + " " + vg.shortestPath(e).size() + " " + vg.shortestPath(f).size());
	}

	private static int count(Iterable<?> it) {
		int n = 0;
		for (var _: it) n++;
		return n;
	}

	// Draws an H, then smaller ones at its 4 ends: a real tree, with 4096 leaves at the same distance.
	private static void tree(int[][] m, int l, int c, int s) {
		if (s < 2) return;
		for (int i = -s; i <= s; i++) m[l][c + i] = m[l + i][c - s] = m[l + i][c + s] = 1;
		for (int i: new int[] { -s, s }) for (int j: new int[] { -s, s }) tree(m, l + i, c + j, s / 2);
	}
}
