package aoc2026;

import java.util.LinkedList;
import java.util.Queue;

import tools.collections.map.Mii;
import tools.collections.pos.Sp;
import tools.scanner.Scan;
import tools.strings.S;
import tools.tables.Table;
import tools.tuple.Pos;

public class Day09_2 {
	private static int[][] map = Table.wall(Scan.readMapRaw());
	public static void main(String[] args) {
		
		Table.replace(map, '#', 0x2222);
		Table.replace(map, '.', 0x0000);
		Table.replace(map, 'F', 0x2121);
		Table.replace(map, '7', 0x2112);
		Table.replace(map, 'L', 0x1221);
		Table.replace(map, 'J', 0x1212);
		Table.replace(map, '|', 0x1122);
		Table.replace(map, '-', 0x2211);
		
		while (Table.count(map, x -> Integer.bitCount(x & 0xffff) < 4) > 0) {
			int id = 0x10000;
			for (int l = 0; l < map.length; l++) {
				for (int c = 0; c < map[0].length; c++) {
					if (map[l][c] == 0x2222 || (map[l][c] & 0xffff0000) != 0) continue;
					Sp processed = new Sp();
					Queue<Pos> queue = new LinkedList<>();
					queue.add(new Pos(l, c));
					while (!queue.isEmpty()) {
						Pos p = queue.poll();
						if (processed.contains(p)) continue;
						processed.add(p);
						int v = map[p.l][p.c];
						map[p.l][p.c] &= 0xffff;
						map[p.l][p.c] |= id;
						if ((v & 0x1000) != 0) queue.add(p.up());
						if ((v & 0x0100) != 0) queue.add(p.down());
						if ((v & 0x0010) != 0) queue.add(p.left());
						if ((v & 0X0001) != 0) queue.add(p.right());
					}
					id += 0x10000;
				}
			}
			process();
			map = Table.map(map, x -> x & 0x3333);
		}
		
		map = Table.shrink(map);
		Table.replace(map, 0x2222, '#');
		Table.replace(map, 0x2121, 'F');
		Table.replace(map, 0x2112, '7');
		Table.replace(map, 0x1221, 'L');
		Table.replace(map, 0x1212, 'J');
		Table.replace(map, 0x1122, '|');
		Table.replace(map, 0x2211, '-');

		long time = 0;
		Mii mics = Mii.of('|', 2, '-', 3, 'F', 5, '7', 7, 'L', 11, 'J', 13, '#', 0, '.', 0);
		for (int l = 0; l < map.length; l++) {
			for (int c = 0; c < map[0].length; c++) {
				time += mics.get(map[l][c]) * (1 + l + 1000 * c);
			}
		}
		S.o(time);
	}
	
	private static void process() {
		boolean change;
		do {
			change = false;
			for (int l = 1; l < map.length - 1; l++) {
				for (int c = 1; c < map[0].length - 1; c++) {
					if (Integer.bitCount(map[l][c] & 0x3333) == 4) continue;
					boolean edit = false;
					if ((map[l][c] & 0x0300) == 0 && (map[l+1][c] & 0x1000) != 0) { edit = true; map[l][c] |= 0x0100; }
					else if ((map[l][c] & 0x0300) == 0 && ((map[l+1][c] & 0x2000) != 0 || (map[l][c] & 0xffff0000) == (map[l+1][c] & 0xffff0000))) { edit = true; map[l][c] |= 0x0200; }
					if ((map[l][c] & 0x3000) == 0 && (map[l-1][c] & 0x0100) != 0) { edit = true; map[l][c] |= 0x1000; }
					else if ((map[l][c] & 0x3000) == 0 && ((map[l-1][c] & 0x0200) != 0 || (map[l][c] & 0xffff0000) == (map[l-1][c] & 0xffff0000))) { edit = true; map[l][c] |= 0x2000; }
					if ((map[l][c] & 0x0003) == 0 && (map[l][c+1] & 0x0010) != 0) { edit = true; map[l][c] |= 0x0001; }
					else if ((map[l][c] & 0x0003) == 0 && ((map[l][c+1] & 0x0020) != 0 || (map[l][c] & 0xffff0000) == (map[l][c+1] & 0xffff0000))) { edit = true; map[l][c] |= 0x0002; }
					if ((map[l][c] & 0x0030) == 0 && (map[l][c-1] & 0x0001) != 0) { edit = true; map[l][c] |= 0x0010; }
					else if ((map[l][c] & 0x0030) == 0 && ((map[l][c-1] & 0x0002) != 0 || (map[l][c] & 0xffff0000) == (map[l][c-1] & 0xffff0000))) { edit = true; map[l][c] |= 0x0020; }
					if (edit) {
						change = true;
						int yes = Integer.bitCount(map[l][c] & 0x1111);
						int no = Integer.bitCount(map[l][c] & 0x2222);
						if (yes > 2 || no > 2) {
							S.o("ERROR", l, c, yes, no, Integer.toHexString(map[l][c]));
							System.exit(1);
						}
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
	}
	
	// DEBUG
	
	static void showTable() {
		int[][] t = Table.copy(map);
		Table.apply(t, x -> x & 0xffff);
		Table.apply(t, x -> Integer.bitCount(x) < 4 ? '.' : x);
		Table.replace(t, 0x2222, '#');
		Table.replace(t, 0x2121, 'F');
		Table.replace(t, 0x2112, '7');
		Table.replace(t, 0x1221, 'L');
		Table.replace(t, 0x1212, 'J');
		Table.replace(t, 0x1122, '|');
		Table.replace(t, 0x2211, '-');
		Table.printMap(t);
	}
	
	static void showCodes() {
		for (int l = 0; l < map.length; l++) {
			for (int c = 0; c < map[0].length; c++) {
				S.p(Integer.toString((map[c][l] & 0xffff), 16), "");
			}
			S.o();
		}
	}
	
	static void showFamilies() {
		for (int l = 0; l < map.length; l++) {
			for (int c = 0; c < map[0].length; c++) {
				S.p((char) ((map[l][c] >> 16) + '@'));
			}
			S.o();
		}
	}
}
