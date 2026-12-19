package tooltests.fixes;

import java.util.Arrays;

import tools.collections.multi.Liii;
import tools.collections.multi.Lll;
import tools.scanner.Scan;
import tools.scanner.list.ScanLiii;
import tools.scanner.list.ScanLll;
import tools.tables.Table;

// Regression test for batch 5 of the Tools bug hunt (input reading and tables).
public class CGS_InputFixes {
	public static void main(String[] args) {
		System.out.println("readMapSpaced: " + Arrays.deepToString(Scan.readMapSpaced(2)));
		System.out.println("readMapIntCLSpaced: " + Arrays.deepToString(Scan.readMapIntCLSpaced()));
		Scan.skipLines(1); // Remaining end of line, then empty line
		Lll lll = ScanLll.readRaw();
		System.out.println("ScanLll.readRaw: " + lll);
		Liii liii = ScanLiii.readRaw();
		System.out.println("ScanLiii.readRaw: " + liii.size() + " triples");
		System.out.println("readMapRawSpaced: " + Arrays.deepToString(Scan.readMapRawSpaced()));

		System.out.println("Table.expand: " + Arrays.deepToString(Table.expand(new int[] { 1, 2, 3, 4, 5, 6 }, 2)));
		int[][][] w = Table.wall(new int[2][2][4], 9);
		int[][][] w2 = Table.wall(new int[4][2][2], 9);
		System.out.println("Table.wall 3D: " + w[1][1][5] + " " + w[1][1][1] + " " + w2[1][1][3] + " " + w2[5][1][1]);
	}
}
