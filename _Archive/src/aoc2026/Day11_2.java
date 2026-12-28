package aoc2026;

import tools.collections.int64.Ll;
import tools.collections.int64.Sl;
import tools.collections.multi.Lll;
import tools.collections.string.Ls;
import tools.scanner.Scan;
import tools.strings.S;
import tools.structures.interval.IntervalDiscreteFlatSet;
import tools.tuple.LL;

public class Day11_2 {
	public static void main(String[] args) {
		var is = new IntervalDiscreteFlatSet(Lll.of(new LL(2026, 2026)));
		for (String s: new Ls(Scan.readRaw()).reversed()) {
			String[] tk = s.split(" ");
			Ll vals = new Ll(s);
			long min = tk.length == 9 && tk[7].equals(">") ? vals.get(1) + 1 : Long.MIN_VALUE;
			long max = tk.length == 9 && tk[7].equals("<") ? vals.get(1) - 1 : Long.MAX_VALUE;
			var ns = new IntervalDiscreteFlatSet(is);
			ns.remove(min, max);
			for (LL i: is) {
				long a = tk[2].equals("acc") ? i.a - vals.get(0) : vals.get(0) - i.a;
				long b = tk[2].equals("acc") ? i.b - vals.get(0) : vals.get(0) - i.b;
				LL ll = new LL(Math.max(min, Math.min(a, b)), Math.min(max, Math.max(a, b)));
				if (ll.a <= ll.b) ns.add(ll);
			}
			is = ns;
		}
		S.o(is.flatSize());
	}

	static void simple(int maxLines) {
		Ls in = new Ls(Scan.readRaw()).reversed();
		Ll accs = Ll.of(2026);
		if (maxLines < in.size()) in = in.subbed(0, maxLines);
		int z = in.size();
		for (String s: in) {
			S.o(z--, s, "Size;", accs.size(), "Range:", accs.max() - accs.min() + 1,
					"Min:", accs.min(), "Max:", accs.max());
			String[] tk = s.split(" ");
			Ll vals = new Ll(s);
			Sl l = new Sl();
			for (int i = 0; i < accs.size(); i++) {
				long acc = accs.get(i);
				if (tk.length == 9) {
					if (tk[7].equals("<")) {
						if (acc >= vals.get(1)) l.add(acc);
						long v = tk[2].equals("acc") ? acc - vals.get(0) : vals.get(0) - acc;
						if (v < vals.get(1)) l.add(v);
					} else {
						if (acc <= vals.get(1)) l.add(acc);
						long v = tk[2].equals("acc") ? acc - vals.get(0) : vals.get(0) - acc;
						if (v > vals.get(1)) l.add(v);
					}
				} else {
					if (tk[2].equals("acc")) l.add(acc - vals.get(0));
					else l.add(vals.get(0) - acc);
				}
			}
			accs = new Ll(l);
		}
		S.o("final:", accs.size());
	}
}
