package aoc2026;

import tools.collections.map.Msi;
import tools.scanner.Scan;
import tools.solver.Solver;
import tools.strings.S;

public class Day07_2 {
	static String[] in = Scan.readRaw();
	static Msi m = new Msi();
	static int index(String s) {
		Integer r = m.getOrDefault(s, m.size());
		m.put(s, r);
		return r;
	}
	
	public static void main(String[] args) {
		find("SHOVEL");
		find("X");
	}
	
	private static void find(String location) {
		for (String line: in) {
			String[] t = line.split(" ");
			if (t[2].equals("at")) index(t[0]);
			else if (t[2].equals("between")) {
				index(t[0]);
				index(t[3]);
				index(t[5]);
			}
			else {
				index(t[0]);
				index(t[4]);
			}
		}
		
		int n = m.size();
		double[][] c = new double[n][n];
		double[] x = new double[n];
		double[] y = new double[n];
		
		for (int i = 0; i<in.length; i++) {
			String[] t = in[i].split(" ");
			if (t[2].equals("at")) {
				String[] t2 = t[3].split(",");
				c[i][index(t[0])] = 1;
				x[i] = Double.parseDouble(t2[0]);
				y[i] = Double.parseDouble(t2[1]);
			}
			else if (t[2].equals("between")) {
				c[i][index(t[3])] = 1;
				c[i][index(t[0])] = -2;
				c[i][index(t[5])] = 1;
			}
			else {
				String[] t2 = t[2].split(",");
				c[i][index(t[0])] = 1;
				c[i][index(t[4])] = -1;
				x[i] = Double.parseDouble(t2[0]);
				y[i] = Double.parseDouble(t2[1]);
			}
		}
		
		double[] sx = Solver.analyze(c, x).particular();
		double[] sy = Solver.analyze(c, y).particular();
		S.o(location + ": " + (int) sx[index(location)] + "," + (int) sy[index(location)]);
	}
}
