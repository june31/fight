package aoc2026;

import tools.bfs.BFS;
import tools.collections.character.Lc;
import tools.collections.map.Mco;
import tools.reference.DijkstraL;
import tools.scanner.Scan;
import tools.strings.S;

public class Day12 {
	static final int ROOM_NB = 36;
	static final int N = 18;
	
	public static void main(String[] args) {
		Lc rooms = new Lc();
		Mco<int[][]> recs = new Mco<>();
		Mco<int[][]> muns = new Mco<>();
		Mco<long[]> lns = new Mco<>();
		for (int i = 0; i < ROOM_NB; i++) {
			char r = Scan.readLine().charAt(6);
			rooms.add(r);
			Scan.readLine();
			recs.put(r, Scan.readMapRaw());
			int[][] mun = Scan.readMapRaw();
			mun[0][N/2] = 'A';
			mun[N/2][N] = 'B';
			mun[N][N/2] = 'C';
			mun[N/2][0] = 'D';

			long[] ln = new long[6];
			BFS bfs = new BFS(mun);
			bfs.setEnd('D');
			if (bfs.diffuse('A').found) ln[0] = bfs.turn;
			if (bfs.diffuse('B').found) ln[1] = bfs.turn;
			if (bfs.diffuse('C').found) ln[2] = bfs.turn;
			bfs.setEnd('C');
			if (bfs.diffuse('A').found) ln[3] = bfs.turn;
			if (bfs.diffuse('B').found) ln[4] = bfs.turn;
			bfs.setEnd('B');
			if (bfs.diffuse('A').found) ln[5] = bfs.turn;
			lns.put(r, ln);
			muns.put(r, mun);
			if (i < ROOM_NB - 1) Scan.readLine();
		}
		
		for (int step = 0; step <= 8; step++) {
			Mco<long[]> lns2 = new Mco<>();
			for (char room : rooms) {
				int[][] rec = recs.get(room);
				long[][] dijks = new long[(N+1)*(N+1)*4][(N+1)*(N+1)*4];
				for (int l = 0; l < N+1; l++) {
					for (int c = 0; c < N+1; c++) {
						int z = (l*(N+1)+c)*4;
						long[] ln = lns.get((char) rec[l][c]);
						dijks[z+0][z+3] = ln[0];
						dijks[z+3][z+0] = ln[0];
						dijks[z+1][z+3] = ln[1];
						dijks[z+3][z+1] = ln[1];
						dijks[z+2][z+3] = ln[2];
						dijks[z+3][z+2] = ln[2];
						dijks[z+0][z+2] = ln[3];
						dijks[z+2][z+0] = ln[3];
						dijks[z+1][z+2] = ln[4];
						dijks[z+2][z+1] = ln[4];
						dijks[z+0][z+1] = ln[5];
						dijks[z+1][z+0] = ln[5];
						if (l < N) {
							dijks[z+2][((l+1)*(N+1)+c)*4] = 1;
							dijks[((l+1)*(N+1)+c)*4][z+2] = 1;
						}
						if (c < N) {
							dijks[z+1][z+7] = 1;
							dijks[z+7][z+1] = 1;
						}
					}
				}
				DijkstraL dijkstra = new DijkstraL(dijks);
				long[] resD = dijkstra.calc(N/2*(N+1)*4+3);
				long[] resC = dijkstra.calc((N*(N+1)+N/2)*4+2);
				long[] resB = dijkstra.calc((N/2*(N+1)+N)*4+1);
				long[] ln = new long[6];
				ln[0] = resD[N/2*4+0];
				ln[1] = resD[(N/2*(N+1)+N)*4+1];
				ln[2] = resD[(N*(N+1)+N/2)*4+2];
				ln[3] = resC[N/2*4+0];
				ln[4] = resC[(N/2*(N+1)+N)*4+1];
				ln[5] = resB[N/2*4+0];
				for (int i = 0; i < 6; i++) if (ln[i] == Long.MAX_VALUE) ln[i] = 0;
				lns2.put(room, ln);
			}
			lns = lns2;
		}
		S.o(lns.get('T')[1]);
	}
}
