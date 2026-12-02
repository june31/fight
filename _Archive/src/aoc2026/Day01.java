package aoc2026;

import tools.collections.multi.Lii;
import tools.scanner.list.ScanL;
import tools.strings.S;

public class Day01 {
	public static void main(String[] args) {
		Lii l = new Lii(ScanL.readRaw().counts()).sortedDownValue();
		S.o(l.get(0).i * l.get(1).i * l.get(2).i);
		l = l.sortedUpValue();
		S.o(l.get(0).i * l.get(1).i * l.get(2).i);
	}
}
