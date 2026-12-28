package aoc2026;

import tools.bfs.BFS;
import tools.collections.character.Lc;
import tools.collections.map.Mcc;
import tools.collections.map.Mco;
import tools.scanner.Scan;
import tools.strings.S;
import tools.tables.Table;

public class Day12_s {
	static final String CROSSES = " ╵╶└╷│┌├╴┘─┴┐┤┬┼";

	static char cross(boolean u, boolean d, boolean l, boolean r) {
	    int masque = (u?1:0) | (r?2:0) | (d?4:0) | (l?8:0);
	    return CROSSES.charAt(masque);
	}
	
	public static void main(String[] args) {
		Mcc mcc = new Mcc();
		Lc lc = new Lc();
		Mco<int[][]> recs = new Mco<>();
		for (int i = 0; i < 36; i++) {
			char r = Scan.readLine().charAt(6);
			lc.add(r);
			Scan.readLine();
			recs.put(r, Scan.readMapRaw());
			int[][] mun = Scan.readMapRaw();
			mun[0][9] = 'A';
			mun[9][18] = 'B';
			mun[18][9] = 'C';
			mun[9][0] = 'D';

			BFS bfs = new BFS(mun);
			bfs.setEnd('D');
			int c = 0;
			if (bfs.diffuse('A').found) c |= 9;
			if (bfs.diffuse('B').found) c |= 10;
			if (bfs.diffuse('C').found) c |= 12;
			bfs.setEnd('C');
			if (bfs.diffuse('A').found) c |= 5;
			if (bfs.diffuse('B').found) c |= 6;
			bfs.setEnd('B');
			if (bfs.diffuse('A').found) c |= 3;
			char d = CROSSES.charAt(c);
			mcc.put(r, d);
			if (i < 35) Scan.readLine();
		}
		for (char c : lc) {
			S.o(c);
			int[][] rec = recs.get(c);
			Table.apply(rec, x -> mcc.get((char) x));
			Table.printMap(rec);
			S.o();
		}
	}
}
