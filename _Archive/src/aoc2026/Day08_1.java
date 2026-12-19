package aoc2026;

import tools.collections.character.Lc;
import tools.scanner.Scan;
import tools.strings.S;

public class Day08_1 {
	public static void main(String[] args) {
		char[] seed = Scan.readLine().split(" ")[1].toCharArray();
		int start = Integer.parseInt(Scan.readLine().split(" ")[2]);
		int length = Integer.parseInt(Scan.readLine().split(" ")[2]);
		
		Lc l = new Lc(seed);
		int s = 1;
		int p = 0;
		
		while (l.size() < start + length) {
			for (int i = 0; i < s; i++) {
				l.add(l.get(p + s - i - 1));
			}
			p += 1;
			s++;
		}
		S.o(l.join().substring(start-1, start-1 + length));
	}
}
