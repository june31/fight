package aoc2026;

import tools.collections.int64.Ll;
import tools.scanner.Scan;
import tools.strings.S;

public class Day11_1 {
	public static void main(String[] args) {
		long acc = 2026;
		for (String s: Scan.readRaw()) {
			String[] tk = s.split(" ");
			Ll l = new Ll(s);
			if (tk.length == 9) {
				if (tk[7].equals("<") && acc >= l.get(1)) continue;
				if (tk[7].equals(">") && acc <= l.get(1)) continue;
			}
			if (tk[2].equals("acc")) acc += l.get(0);
			else acc = l.get(0) - acc;
		}
		S.o(acc);
	}
}
