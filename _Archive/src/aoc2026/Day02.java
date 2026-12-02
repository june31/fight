package aoc2026;

import tools.collections.character.Lc;
import tools.scanner.Scan;
import tools.strings.S;

public class Day02 {
	public static void main(String[] args) {
		char[] in = Scan.readChars();
		char[] r = "roygbv".toCharArray();

		// Star 1 
		int i = 0;
		for (char c: in) while (c != r[++i % 6]);
		S.o(i);

		// Star 2
		Lc l = new Lc(in);
		i = 0;
		while (!l.isEmpty()) {
			int maxj = 0;
			int maxk = 0;
			for (int j=0; j<l.size(); j++) {
				int c = l.get(j);
				int k = 0;
				while (c != r[(i + ++k) % 6]);
				if (maxk < k) {
					maxk = k;
					maxj = j;
				}
			}
			i += maxk;
			l.remove(maxj);
		}
		S.o(i);
	}
}
