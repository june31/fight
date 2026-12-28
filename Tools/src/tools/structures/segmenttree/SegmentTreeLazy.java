package tools.structures.segmenttree;

// Nouveau: Doit faire un exercice dessus
// Segment tree with updates of whole intervals (lazy propagation): add or set a value from a to b, get the sum, min or max from a to b.
// All the bounds are included. Each call is in log(n). See SegmentTreeLong if only single values change.
public class SegmentTreeLazy {
	private final int n;
	private final long[] sum, min, max;
	private final long[] toAdd; // to be propagated to the children, after toSet
	private final long[] toSet;
	private final boolean[] hasSet;

	public SegmentTreeLazy(int size) { this(new long[size]); }
	public SegmentTreeLazy(long[] vals) {
		n = vals.length;
		int s = Math.max(1, 4 * n);
		sum = new long[s];
		min = new long[s];
		max = new long[s];
		toAdd = new long[s];
		toSet = new long[s];
		hasSet = new boolean[s];
		if (n > 0) build(1, 0, n - 1, vals);
	}

	public void add(int a, int b, long v) { if (a <= b) update(1, 0, n - 1, a, b, v, false); }
	public void set(int a, int b, long v) { if (a <= b) update(1, 0, n - 1, a, b, v, true); }

	// 0 if a > b
	public long sum(int a, int b) { return a > b ? 0 : get(1, 0, n - 1, a, b, 0); }
	// Long.MAX_VALUE if a > b
	public long min(int a, int b) { return a > b ? Long.MAX_VALUE : get(1, 0, n - 1, a, b, 1); }
	// Long.MIN_VALUE if a > b
	public long max(int a, int b) { return a > b ? Long.MIN_VALUE : get(1, 0, n - 1, a, b, 2); }

	private void build(int i, int l, int r, long[] vals) {
		if (l == r) {
			sum[i] = min[i] = max[i] = vals[l];
			return;
		}
		int m = (l + r) / 2;
		build(2 * i, l, m, vals);
		build(2 * i + 1, m + 1, r, vals);
		merge(i);
	}

	private void merge(int i) {
		sum[i] = sum[2 * i] + sum[2 * i + 1];
		min[i] = Math.min(min[2 * i], min[2 * i + 1]);
		max[i] = Math.max(max[2 * i], max[2 * i + 1]);
	}

	// Updates the whole interval of the node i
	private void apply(int i, int size, long v, boolean set) {
		if (set) {
			sum[i] = v * size;
			min[i] = max[i] = toSet[i] = v;
			hasSet[i] = true;
			toAdd[i] = 0;
		} else {
			sum[i] += v * size;
			min[i] += v;
			max[i] += v;
			toAdd[i] += v;
		}
	}

	private void propagate(int i, int l, int m, int r) {
		if (hasSet[i]) {
			apply(2 * i, m - l + 1, toSet[i], true);
			apply(2 * i + 1, r - m, toSet[i], true);
			hasSet[i] = false;
		}
		if (toAdd[i] != 0) {
			apply(2 * i, m - l + 1, toAdd[i], false);
			apply(2 * i + 1, r - m, toAdd[i], false);
			toAdd[i] = 0;
		}
	}

	private void update(int i, int l, int r, int a, int b, long v, boolean set) {
		if (a <= l && r <= b) {
			apply(i, r - l + 1, v, set);
			return;
		}
		int m = (l + r) / 2;
		propagate(i, l, m, r);
		if (a <= m) update(2 * i, l, m, a, b, v, set);
		if (b > m) update(2 * i + 1, m + 1, r, a, b, v, set);
		merge(i);
	}

	private long get(int i, int l, int r, int a, int b, int type) {
		if (a <= l && r <= b) return type == 0 ? sum[i] : type == 1 ? min[i] : max[i];
		int m = (l + r) / 2;
		propagate(i, l, m, r);
		if (b <= m) return get(2 * i, l, m, a, b, type);
		if (a > m) return get(2 * i + 1, m + 1, r, a, b, type);
		long x = get(2 * i, l, m, a, b, type);
		long y = get(2 * i + 1, m + 1, r, a, b, type);
		return type == 0 ? x + y : type == 1 ? Math.min(x, y) : Math.max(x, y);
	}
}
