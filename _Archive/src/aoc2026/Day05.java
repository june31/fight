package aoc2026;

import tools.collections.int32.Si;
import tools.collections.string.Ls;
import tools.scanner.list.ScanLs;
import tools.strings.S;

public class Day05 {
	static Ls in = ScanLs.readLine().added("[*1]");
	static int n = in.size();
	static Si res = new Si();
	
	public static void main(String[] args) {
		// Star 1
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				for (int k = 0; k < n; k++) {
					int r = 0;
					r = op(r, in.get(i));
					r = op(r, in.get(j));
					r = op(r, in.get(k));
					res.add(r);
				}
			}
		}
		S.o(res.sum());
		
		// Star 2
		res.clear();
		rec(0);
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				for (int k = 0; k < n; k++) {
					int r = 0;
					r = op(r, in.get(i));
					r = op(r, in.get(j));
					r = op(r, in.get(k));
					res.add(r);
				}
			}
		}
		S.o(res.sum());
	}
	
	private static void rec(int v) {
		if (v > 9999 || res.contains(v)) return;
		res.add(v);
		for (int i = 0; i < n; i++)
			rec(op(v, in.get(i)));
	}

	private static int op(int i, String com) {
		if (com.equals("[oct]")) return Integer.parseInt(Integer.toOctalString(i));
		if (com.equals("[bksp]")) return i / 10;
		if (com.charAt(1) == '*') return i * (com.charAt(2) - '0');
		if (com.charAt(1) == '/') return i / (com.charAt(2) - '0');
		if (com.charAt(2) == '-') return Integer.parseInt(("" + i).replace(com.charAt(1), com.charAt(4)));
		return i * 10 + (com.charAt(1) - '0');
	}
}
