package tooltests.collections;

import tools.collections.bool.Lb;
import tools.collections.character.Lc;
import tools.collections.character.Sc;
import tools.collections.float64.Ld;
import tools.collections.int32.L;
import tools.collections.multi.LLb;
import tools.collections.multi.LLc;
import tools.collections.multi.LLd;
import tools.collections.multi.LLi;
import tools.collections.multi.LLn;
import tools.collections.multi.LLo;
import tools.collections.multi.LLp;
import tools.collections.multi.LLs;
import tools.collections.multi.Liil;
import tools.collections.multi.Lio;
import tools.collections.multi.Loo;
import tools.collections.multi.Sis;
import tools.collections.multi.Ssi;
import tools.collections.multi.int64.LLl;
import tools.collections.int64.Ll;
import tools.collections.node.Ln;
import tools.collections.object.Lo;
import tools.collections.object.So;
import tools.collections.pos.Lp;
import tools.collections.pos.Sp3;
import tools.collections.string.Ls;
import tools.scanner.list.ScanLs;
import tools.tuple.IIL;
import tools.tuple.IS;
import tools.tuple.Pos;
import tools.tuple.Pos3;
import tools.tuple.SI;

// Lists of lists, lists of tuples and sets added to complete the API (December 2026).
// Input: words.
public class CGS_NewLists {
	public static void main(String[] args) {
		Ls words = ScanLs.readLine();

		LLp llp = LLp.of(Lp.of(new Pos(0, 1), new Pos(2, 3)), new Lp(), Lp.of(new Pos(4, 5)), new Lp());
		LLp copy = llp.copy();
		copy.first().add(9, 9);
		System.out.println("LLp: " + llp.filtered(l -> !l.isEmpty()) + " " + llp.distinct().size() + " " + copy.first().size() + " " + llp.first().size() + " " + llp.g(-2));
		System.out.println("LLb: " + LLb.of(Lb.of(true, false), Lb.of(true)).mapped(l -> l.negated()));
		System.out.println("LLd: " + LLd.of(Ld.of(1, 2.5), Ld.of(3)).last());
		LLc llc = new LLc();
		for (String w : words) llc.add(new Lc(w.toCharArray()));
		System.out.println("LLc: " + llc.mapped(l -> l.reversed()));
		LLo<String> llo = LLo.of(Lo.of("a", "b"), Lo.of("c"), Lo.of("c"));
		System.out.println("LLo: " + llo.distinct() + " " + llo.copy().equals(llo));

		System.out.println("LLi: " + LLi.of(L.of(1), L.of(1), L.of(2)).distinct() + " " + LLi.of(L.of(1), L.of(2)).g(-1));
		System.out.println("LLl: " + LLl.of(Ll.of(1), Ll.of(2, 3)).mapped(l -> l.reversed()));
		System.out.println("LLs: " + LLs.of(words, words).distinct().copy());
		System.out.println("LLn: " + LLn.of(new Ln(), new Ln()).filtered(l -> l.isEmpty()).copy().size());

		Lio<String> lio = new Lio<>();
		for (String w : words) lio.addIO(w.length(), w);
		System.out.println("Lio: " + lio.sortedUp() + " " + lio.sortedDown().objects() + " " + lio.integers() + " " + lio.min() + " " + lio.max() + " " + lio.sum() + " " + lio.median());
		System.out.println("Lio.subbed: " + lio.subbed(0, lio.size(), 2) + " " + lio.subbed(0, -1, -1) + " " + lio.array().length);
		Loo<String, Pos> loo = new Loo<String, Pos>().addOO("x", new Pos(1, 2)).addOO("y", new Pos(3, 4));
		System.out.println("Loo: " + loo.reversed() + " " + loo.toAList() + " " + loo.toBList() + " " + loo.array()[0]);
		Liil liil = Liil.of(new IIL(2, 1, 5), new IIL(1, 3, 1L << 40), new IIL(1, 2, 7));
		System.out.println("Liil: " + liil.sortedUp123() + " " + liil.sortedDown312() + " " + liil.count(e -> e.line == 1));

		Sc sc = new Sc(words.join("").toCharArray());
		System.out.println("Sc: " + sc.toList().join() + " " + Sc.of('b', 'a', 'b'));
		System.out.println("So: " + So.of(new Pos(1, 1), new Pos(0, 5), new Pos(1, 1)).toList());
		System.out.println("Sp3: " + Sp3.of(new Pos3(1, 2, 3), new Pos3(1, 2, 0), new Pos3(1, 2, 3), new Pos3(0, 9, 9)).toList());
		System.out.println("Sis: " + Sis.of(new IS(2, "a"), new IS(1, "b"), new IS(1, "a"), new IS(1, "b")).toList());
		System.out.println("Ssi: " + Ssi.of(new SI("b", 1), new SI("a", 2), new SI("a", 1), new SI("b", 1)).toList());
	}
}
