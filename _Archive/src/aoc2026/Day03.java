package aoc2026;

import tools.scanner.Scan;
import tools.strings.S;
import tools.tables.Table;

public class Day03 {
	public static void main(String[] args) {
		var map = Scan.readMapRaw();

		// Star 1
		for (int l=0; l<map.length; l++) {
			for (int c=0; c<map[0].length; c++) {
				if (map[l][c] == '#') {
					for (int i=1; i<map.length-l; i++) {
						if (Table.get(map, l+i, c) == '#'
								&& Table.get(map, l, c+i) == '#'
								&& Table.get(map, l+i, c+i) == '#') {
							S.inc();
						}
					}
				}
			}			
		}
		S.score();

		// Star 2
		S.clear();
		for (int l=0; l<map.length; l++) {
			for (int c=0; c<map[0].length; c++) {
				if (map[l][c] == '#') {
					for (int i=1; i<map.length; i++) {
						for (int j=0; j<i; j++) {
							if (Table.get(map, l-j, c+i-j) == '#'
									&& Table.get(map, l+i-2*j, c+i) == '#'
									&& Table.get(map, l+i-j, c+j) == '#') {
								S.inc();
							}
						}
					}
				}
			}
		}
		S.score();
	}
}
