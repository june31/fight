package aoc2026;

import tools.collections.map.Mii;
import tools.scanner.Scan;
import tools.strings.S;
import tools.tables.Table;

public class Day09_1 {
	public static void main(String[] args) {
		int[][] map = Table.wall(Scan.readMapRaw());
		Table.replace(map, '#', 0x2222);
		Table.replace(map, '.', 0x0000);
		Table.replace(map, 'F', 0x2121);
		Table.replace(map, '7', 0x2112);
		Table.replace(map, 'L', 0x1221);
		Table.replace(map, 'J', 0x1212);
		Table.replace(map, '|', 0x1122);
		Table.replace(map, '-', 0x2211);
		
		boolean change;
		do {
			change = false;
			for (int l = 1; l < map.length - 1; l++) {
				for (int c = 1; c < map[0].length - 1; c++) {
					if (Integer.bitCount(map[l][c]) == 4) continue;
					boolean edit = false;
					if ((map[l][c] & 0x0300) == 0 && (map[l+1][c] & 0x1000) != 0) { edit = true; map[l][c] |= 0x0100; }
					if ((map[l][c] & 0x0300) == 0 && (map[l+1][c] & 0x2000) != 0) { edit = true; map[l][c] |= 0x0200; }
					if ((map[l][c] & 0x3000) == 0 && (map[l-1][c] & 0x0100) != 0) { edit = true; map[l][c] |= 0x1000; }
					if ((map[l][c] & 0x3000) == 0 && (map[l-1][c] & 0x0200) != 0) { edit = true; map[l][c] |= 0x2000; }
					if ((map[l][c] & 0x0003) == 0 && (map[l][c+1] & 0x0010) != 0) { edit = true; map[l][c] |= 0x0001; }
					if ((map[l][c] & 0x0003) == 0 && (map[l][c+1] & 0x0020) != 0) { edit = true; map[l][c] |= 0x0002; }
					if ((map[l][c] & 0x0030) == 0 && (map[l][c-1] & 0x0001) != 0) { edit = true; map[l][c] |= 0x0010; }
					if ((map[l][c] & 0x0030) == 0 && (map[l][c-1] & 0x0003) != 0) { edit = true; map[l][c] |= 0x0020; }
					if (edit) {
						change = true;
						int yes = Integer.bitCount(map[l][c] & 0x1111);
						int no = Integer.bitCount(map[l][c] & 0x2222);
						if (yes == 2) {
							if ((map[l][c] & 0x3000) == 0) map[l][c] |= 0x2000;  
							if ((map[l][c] & 0x0300) == 0) map[l][c] |= 0x0200;  
							if ((map[l][c] & 0x0030) == 0) map[l][c] |= 0x0020;  
							if ((map[l][c] & 0x0003) == 0) map[l][c] |= 0x0002;  
						} else if (no == 2) {
							if ((map[l][c] & 0x3000) == 0) map[l][c] |= 0x1000;  
							if ((map[l][c] & 0x0300) == 0) map[l][c] |= 0x0100;  
							if ((map[l][c] & 0x0030) == 0) map[l][c] |= 0x0010;  
							if ((map[l][c] & 0x0003) == 0) map[l][c] |= 0x0001;  
						}
					}
				}
			}
		} while (change);
		
		map = Table.map(Table.shrink(map), c -> Integer.bitCount(c) < 4 ? 0 : c);
		Table.replace(map, 0x2222, '#');
		Table.replace(map, 0x0000, '.');
		Table.replace(map, 0x2121, 'F');
		Table.replace(map, 0x2112, '7');
		Table.replace(map, 0x1221, 'L');
		Table.replace(map, 0x1212, 'J');
		Table.replace(map, 0x1122, '|');
		Table.replace(map, 0x2211, '-');
		Table.printMap(map);
		
		long time = 0;
		Mii mics = Mii.of('|', 2, '-', 3, 'F', 5, '7', 7, 'L', 11, 'J', 13, '#', 0, '.', 0);
		for (int l = 0; l < map.length; l++) {
			for (int c = 0; c < map[0].length; c++) {
				time += mics.get(map[l][c]) * (1 + l + 1000 * c);
			}
		}
		S.o(time);
		S.o(Table.count(map, '.'));
	}
}
