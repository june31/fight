package tools.bfs.util;

import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntSupplier;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;

import tools.collections.pos.Lp;
import tools.function.BiIntConsumer;
import tools.function.BiIntToIntFunction;
import tools.tables.Table;
import tools.tuple.Pos;

@SuppressWarnings("unchecked")
public abstract class BFS2DBase<T> {
	
	protected final long USED_BIT = 1l<<31; // to differentiate unused backtrack and backtrack to (0, 0)

	public final int[][] map;
	public boolean found;
	public int scanned; // includes start
	public int l1;
	public int c1;
	public int l2;
	public int c2;
	public int v1;
	public int v2;
	public int turn;
	public Lp visited;
	public boolean hCycle;
	public boolean vCycle;
	
	public Predicate<BFS2DBase<T>> moveCondition = _ -> v2 != '#';
	public Predicate<BFS2DBase<T>> endCondition = _ -> false;
	public Consumer<BFS2DBase<T>> sideEffect = _ -> {};
	protected boolean firstEffect = false;
	protected boolean testStart = true;

	public final int lineNb;
	public final int colNb;
	
	protected boolean clean = true;
	
	// See BFS2DHelper class for additional move strategies
	public Function<BFS2DBase<T>, List<Runnable>> moves = _ -> List.of(
			() -> { c2++; },
			() -> { c2--; },
			() -> { l2++; },
			() -> { l2--; });

	// bits 0 to 30 store L.
	// bit 31 is reserved for use purposes.
	// bits 32 to 62 store C.
	protected final long[] backtrack;
	
	public BFS2DBase(int[][] table) {
		map = table;
		lineNb = map.length;
		colNb = map[0].length;
		backtrack = new long[lineNb * colNb];
	}
	
	public T disableFirstEffect() {
		firstEffect = false;
		return (T) this;
	}		
	
	public T setSideEffect(Consumer<BFS2DBase<T>> p) {
		sideEffect = p;
		return (T) this;
	}
	
	public T setSideEffect(BiIntConsumer i2c) {
		sideEffect = _ -> i2c.accept(l2, c2);
		return (T) this;
	}

	public T setValue(int i) {
		sideEffect = _ -> map[l2][c2] = i;
		return (T) this;
	}

	public T setValue(IntUnaryOperator iuo) {
        sideEffect = _ -> map[l2][c2] = iuo.applyAsInt(v2);
   		return (T) this;
	}

	public T setValue(IntSupplier is) {
		sideEffect = _ -> map[l2][c2] = is.getAsInt();
		return (T) this;
	}

	public T setValue(BiIntToIntFunction i2if) {
		sideEffect = _ -> map[l2][c2] = i2if.apply(l2, c2);
		return (T) this;
	}
	
	public T setPossibleMoves(Function<BFS2DBase<T>, List<Runnable>> moves) {
		this.moves = moves;
		return (T) this;
	}
	
	public T setCyclic(boolean horizontal, boolean vertical) {
		hCycle = horizontal;
		vCycle = vertical;
		return (T) this;
	}
	
	// To be called after a move. Returns false if (l2, c2) is outside the map.
	protected boolean wrap() {
		if (vCycle) l2 = Math.floorMod(l2, lineNb);
		if (hCycle) c2 = Math.floorMod(c2, colNb);
		return l2 >= 0 && l2 < lineNb && c2 >= 0 && c2 < colNb;
	}

	public T setWall(int c) {
		moveCondition = _ -> v2 != c;
		return (T) this;
	}

	public T setWall(int... cs) {
		moveCondition = b -> { for (int c: cs) if (b.v2 == c) return false; return true; };
		return (T) this;
	}

	public T setMoveCondition(Predicate<BFS2DBase<T>> p) {
		moveCondition = p;
		return (T) this;
	}
	
	public T setEnd(int c) {
		endCondition = _ -> v2 == c;
		return (T) this;
	}

	public T setEnd(Pos p) {
		endCondition = _ -> l2 == p.l && c2 == p.c;
		return (T) this;
	}
	
	public T setEnd(int l, int c) {
		endCondition = _ -> l2 == l && c2 == c;
		return (T) this;
	}

	public T setEnd(Predicate<BFS2DBase<T>> bs) {
		endCondition = bs;
		return (T) this;
	}

	public T setTestStart(boolean t) {
		testStart = t;
		return (T) this;
	}

	public T diffuse(int c) { return diffuse(Table.find(map, c)); }
	public T diffuse(Pos p) { return diffuse(p.l, p.c); }
	public abstract T diffuse(int startLine, int startCol);
	
	// This includes the start and the end. The order is start -> end.
	public Lp shortestPath() { return shortestPath(l2, c2); }
	public Lp shortestPath(Pos p) { return shortestPath(p.l, p.c); }
	// Returns null if (l, c) has not been reached by the last diffusion.
	public Lp shortestPath(int l, int c) {
		if (backtrack[l * colNb + c] == 0) return null;
		long bt;
		Lp track = new Lp();
		do {
			track.add(new Pos(l, c));
			bt = backtrack[l * colNb + c];
			l = (int) (bt & Integer.MAX_VALUE);
			c = (int) (bt >> 32);
		} while (bt != -1);
		Collections.reverse(track);
		return track;
	}
}
