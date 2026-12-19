package tooltests.fixes;

import java.util.HashSet;
import java.util.Set;

import tools.collections.bool.Lb;
import tools.collections.character.Lc;
import tools.collections.float64.Ld;
import tools.collections.int32.L;
import tools.collections.int64.Ll;
import tools.collections.multi.Lds;
import tools.collections.multi.Lsi;
import tools.tables.Table;
import tools.tuple.OO;

// Regression test for batch 4 of the Tools bug hunt (collections).
public class CGS_CollectionFixes {
	public static void main(String[] args) {
		System.out.println("and: " + L.of(6, 3).and() + " " + Ll.of(12, 10).and());
		System.out.println("ranges: " + L.rangeExc(5, 0, -2) + " " + L.rangeInc(3, 0, -1) + " " + Ll.rangeExc(2, -1, -1) + " " + Ld.rangeInc(1, 0, -0.5));
		L l = new L();
		l.addAll(1, 2);
		Lc lc = new Lc();
		lc.addAll('a', 'b');
		System.out.println("addAll: " + l + " " + lc);
		System.out.println("cyclic g: " + Ll.of(1, 2, 3).g(-1) + " " + Ld.of(1, 2, 3).g(4));
		System.out.println("median: " + L.of(Integer.MAX_VALUE, Integer.MAX_VALUE).median() + " " + Ll.of(Long.MAX_VALUE, Long.MAX_VALUE).median());
		System.out.println("Lb.subbed(-2, 4): " + Lb.of(true, false, true, false).subbed(-2, 4) + ", step: " + Lb.of(true, false, true, false).subbed(-3, 4, 2));
		Set<OO<String, Integer>> set = new HashSet<>();
		set.add(new OO<>(new String("ab"), 1000));
		set.add(new OO<>(new String("ab"), 1000));
		System.out.println("OO in a HashSet: " + set.size());
		Lsi lsi = new Lsi();
		lsi.addSI("big", 2_000_000_000);
		lsi.addSI("small", -2_000_000_000);
		System.out.println("Lsi sorted by value: " + lsi.sortedUp());
		System.out.println("Table.indexes: " + Table.toString(Table.indexes(new int[] { 2_000_000_000, -2_000_000_000, 0 }), " "));
		Lds lds = new Lds();
		lds.addDS(3e9, "a");
		lds.addDS(4e9, "b");
		System.out.println("Lds min/max: " + lds.min() + " " + lds.max());
	}
}
