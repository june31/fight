package tooltests.collections;

import tools.collections.bool.Lb;
import tools.collections.character.Lc;
import tools.collections.character.Sc;
import tools.collections.float64.Ld;
import tools.collections.float64.Sd;
import tools.collections.int32.L;
import tools.collections.int32.Si;
import tools.collections.int64.Ll;
import tools.collections.int64.Sl;
import tools.collections.nested.LSc;
import tools.collections.nested.LSd;
import tools.collections.nested.LSi;
import tools.collections.nested.LSl;
import tools.collections.nested.LSn;
import tools.collections.nested.LSo;
import tools.collections.nested.LSp;
import tools.collections.nested.LSs;
import tools.collections.nested.SLb;
import tools.collections.nested.SLc;
import tools.collections.nested.SLd;
import tools.collections.nested.SLi;
import tools.collections.nested.SLl;
import tools.collections.nested.SLn;
import tools.collections.nested.SLo;
import tools.collections.nested.SLp;
import tools.collections.nested.SLs;
import tools.collections.nested.SSc;
import tools.collections.nested.SSd;
import tools.collections.nested.SSi;
import tools.collections.nested.SSl;
import tools.collections.nested.SSn;
import tools.collections.nested.SSo;
import tools.collections.nested.SSp;
import tools.collections.nested.SSs;
import tools.collections.node.Ln;
import tools.collections.node.Sn;
import tools.collections.object.Lo;
import tools.collections.object.So;
import tools.collections.pos.Lp;
import tools.collections.pos.Sp;
import tools.collections.string.Ls;
import tools.collections.string.Ss;
import tools.scanner.Scan;
import tools.structures.graph.node.Node;
import tools.tuple.Pos;

// Lists of sets (LS?), sets of sets (SS?) and sets of lists (SL?).
// Input: the coordinates of p.
public class CGS_Nested {
	public static void main(String[] args) {
		Pos p = new Pos(Scan.readInt(), Scan.readInt()), q = new Pos(3, 4);
		Node n = new Node(), m = new Node();

		SLi sli = SLi.of(L.of(1, 2), L.of(2, 1), L.of(1, 2));
		System.out.println("SLi: " + sli + " " + sli.toList().distinct().size() + " " + sli.contains(L.of(2, 1)));

		SSi ssi = SSi.of(Si.of(1, 2), Si.of(2, 1));
		System.out.println("SSi: " + ssi + " " + ssi.toList().distinct().size() + " " + ssi.contains(Si.of(2, 1)));

		LSi lsi = LSi.of(Si.of(1, 2), new Si(), Si.of(2, 1));
		LSi lsiCopy = lsi.copy();
		lsiCopy.first().clear();
		System.out.println("LSi: " + lsi.filtered(e -> !e.isEmpty()).size() + " " + lsi.distinct().size() + " " + lsiCopy.first().size() + " " + lsi.first().size() + " " + lsi.g(-1).equals(lsi.last()));

		SLl sll = SLl.of(Ll.of(1, 2), Ll.of(2, 1), Ll.of(1, 2));
		System.out.println("SLl: " + sll + " " + sll.toList().distinct().size() + " " + sll.contains(Ll.of(2, 1)));

		SSl ssl = SSl.of(Sl.of(1, 2), Sl.of(2, 1));
		System.out.println("SSl: " + ssl + " " + ssl.toList().distinct().size() + " " + ssl.contains(Sl.of(2, 1)));

		LSl lsl = LSl.of(Sl.of(1, 2), new Sl(), Sl.of(2, 1));
		LSl lslCopy = lsl.copy();
		lslCopy.first().clear();
		System.out.println("LSl: " + lsl.filtered(e -> !e.isEmpty()).size() + " " + lsl.distinct().size() + " " + lslCopy.first().size() + " " + lsl.first().size() + " " + lsl.g(-1).equals(lsl.last()));

		SLd sld = SLd.of(Ld.of(1, 2), Ld.of(2, 1), Ld.of(1, 2));
		System.out.println("SLd: " + sld + " " + sld.toList().distinct().size() + " " + sld.contains(Ld.of(2, 1)));

		SSd ssd = SSd.of(Sd.of(1, 2), Sd.of(2, 1));
		System.out.println("SSd: " + ssd + " " + ssd.toList().distinct().size() + " " + ssd.contains(Sd.of(2, 1)));

		LSd lsd = LSd.of(Sd.of(1, 2), new Sd(), Sd.of(2, 1));
		LSd lsdCopy = lsd.copy();
		lsdCopy.first().clear();
		System.out.println("LSd: " + lsd.filtered(e -> !e.isEmpty()).size() + " " + lsd.distinct().size() + " " + lsdCopy.first().size() + " " + lsd.first().size() + " " + lsd.g(-1).equals(lsd.last()));

		SLs sls = SLs.of(Ls.of("a", "b"), Ls.of("b", "a"), Ls.of("a", "b"));
		System.out.println("SLs: " + sls + " " + sls.toList().distinct().size() + " " + sls.contains(Ls.of("b", "a")));

		SSs sss = SSs.of(Ss.of("a", "b"), Ss.of("b", "a"));
		System.out.println("SSs: " + sss + " " + sss.toList().distinct().size() + " " + sss.contains(Ss.of("b", "a")));

		LSs lss = LSs.of(Ss.of("a", "b"), new Ss(), Ss.of("b", "a"));
		LSs lssCopy = lss.copy();
		lssCopy.first().clear();
		System.out.println("LSs: " + lss.filtered(e -> !e.isEmpty()).size() + " " + lss.distinct().size() + " " + lssCopy.first().size() + " " + lss.first().size() + " " + lss.g(-1).equals(lss.last()));

		SLc slc = SLc.of(Lc.of('a', 'b'), Lc.of('b', 'a'), Lc.of('a', 'b'));
		System.out.println("SLc: " + slc + " " + slc.toList().distinct().size() + " " + slc.contains(Lc.of('b', 'a')));

		SSc ssc = SSc.of(Sc.of('a', 'b'), Sc.of('b', 'a'));
		System.out.println("SSc: " + ssc + " " + ssc.toList().distinct().size() + " " + ssc.contains(Sc.of('b', 'a')));

		LSc lsc = LSc.of(Sc.of('a', 'b'), new Sc(), Sc.of('b', 'a'));
		LSc lscCopy = lsc.copy();
		lscCopy.first().clear();
		System.out.println("LSc: " + lsc.filtered(e -> !e.isEmpty()).size() + " " + lsc.distinct().size() + " " + lscCopy.first().size() + " " + lsc.first().size() + " " + lsc.g(-1).equals(lsc.last()));

		SLb slb = SLb.of(Lb.of(true, false), Lb.of(false, true), Lb.of(true, false));
		System.out.println("SLb: " + slb + " " + slb.toList().distinct().size() + " " + slb.contains(Lb.of(false, true)));

		SLp slp = SLp.of(Lp.of(p, q), Lp.of(q, p), Lp.of(p, q));
		System.out.println("SLp: " + slp + " " + slp.toList().distinct().size() + " " + slp.contains(Lp.of(q, p)));

		SSp ssp = SSp.of(Sp.of(p, q), Sp.of(q, p));
		System.out.println("SSp: " + ssp + " " + ssp.toList().distinct().size() + " " + ssp.contains(Sp.of(q, p)));

		LSp lsp = LSp.of(Sp.of(p, q), new Sp(), Sp.of(q, p));
		LSp lspCopy = lsp.copy();
		lspCopy.first().clear();
		System.out.println("LSp: " + lsp.filtered(e -> !e.isEmpty()).size() + " " + lsp.distinct().size() + " " + lspCopy.first().size() + " " + lsp.first().size() + " " + lsp.g(-1).equals(lsp.last()));

		SLn sln = SLn.of(Ln.of(n, m), Ln.of(m, n), Ln.of(n, m));
		System.out.println("SLn: " + sln.size() + " " + sln.toList().distinct().size() + " " + sln.contains(Ln.of(m, n)));

		SSn ssn = SSn.of(Sn.of(n, m), Sn.of(m, n));
		System.out.println("SSn: " + ssn.size() + " " + ssn.toList().distinct().size() + " " + ssn.contains(Sn.of(m, n)));

		LSn lsn = LSn.of(Sn.of(n, m), new Sn(), Sn.of(m, n));
		LSn lsnCopy = lsn.copy();
		lsnCopy.first().clear();
		System.out.println("LSn: " + lsn.filtered(e -> !e.isEmpty()).size() + " " + lsn.distinct().size() + " " + lsnCopy.first().size() + " " + lsn.first().size() + " " + lsn.g(-1).equals(lsn.last()));

		SLo<String> slo = SLo.of(Lo.of("a", "b"), Lo.of("b", "a"), Lo.of("a", "b"));
		System.out.println("SLo: " + slo + " " + slo.toList().distinct().size() + " " + slo.contains(Lo.of("b", "a")));

		SSo<String> sso = SSo.of(So.of("a", "b"), So.of("b", "a"));
		System.out.println("SSo: " + sso + " " + sso.toList().distinct().size() + " " + sso.contains(So.of("b", "a")));

		LSo<String> lso = LSo.of(So.of("a", "b"), new So<>(), So.of("b", "a"));
		LSo<String> lsoCopy = lso.copy();
		lsoCopy.first().clear();
		System.out.println("LSo: " + lso.filtered(e -> !e.isEmpty()).size() + " " + lso.distinct().size() + " " + lsoCopy.first().size() + " " + lso.first().size() + " " + lso.g(-1).equals(lso.last()));
	}
}
