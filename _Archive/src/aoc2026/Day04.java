package aoc2026;

import tools.scanner.Scan;
import tools.strings.S;

public class Day04 {
	public static void main(String[] args) {
		String[] all = Scan.readRaw();
		
		// Star 1
		for (String in : all) {
			char[] cs = in.toCharArray();
			STAR1:
			for (int i = 1;; i++) {
				char[] ci = new char[i];
				for (int j = 0; j<cs.length; j++) {
					if (cs[j] != '?') {
						if (ci[j%i] == 0) ci[j%i] = cs[j]; 
						else if (ci[j%i] != cs[j]) continue STAR1;
					}
				}
				S.add(i);
				break;
			}
		}
		S.score();
		
		// Star 2
		S.clear();
		String merged = String.join("", all);
		char[] cs = merged.toCharArray();
		STAR2:
		for (int i = 1;; i++) {
			char[] ci = new char[i];
			for (int j = 0; j<cs.length; j++) {
				if (cs[j] != '?') {
					if (ci[j%i] == 0) ci[j%i] = cs[j]; 
					else if (ci[j%i] != cs[j]) continue STAR2;
				}
			}
			S.add(i);
			break;
		}
		S.score();
	}
}
