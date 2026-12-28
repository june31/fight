package tooltests.collections;

import tools.collections.float64.Ld;
import tools.collections.map.Mcl;
import tools.collections.map.Mclc;
import tools.collections.map.Mcli;
import tools.collections.map.Mclo;
import tools.collections.map.Mcls;
import tools.collections.map.Mco;
import tools.collections.map.Mcsc;
import tools.collections.map.Mcsi;
import tools.collections.map.Mcso;
import tools.collections.map.Mdd;
import tools.collections.map.Mdi;
import tools.collections.map.Mdlp;
import tools.collections.map.Mds;
import tools.collections.map.Mic;
import tools.collections.map.Mnd;
import tools.collections.map.Mnli;
import tools.collections.map.Mno;
import tools.collections.map.Mns;
import tools.collections.map.Mnsn;
import tools.collections.map.Moc;
import tools.collections.map.Moso;
import tools.collections.map.Mpb;
import tools.collections.map.Mpc;
import tools.collections.map.Mpll;
import tools.collections.map.Msb;
import tools.collections.map.Mslb;
import tools.collections.map.Msn;
import tools.collections.multi.Sds;
import tools.collections.multi.Sid;
import tools.collections.multi.Siil;
import tools.collections.multi.Sil;
import tools.collections.multi.Sio;
import tools.collections.multi.Sip;
import tools.collections.multi.Sli;
import tools.collections.multi.Sls;
import tools.collections.multi.Soi;
import tools.collections.multi.Soo;
import tools.collections.multi.Spi;
import tools.collections.multi.Sps;
import tools.collections.multi.Ssd;
import tools.collections.multi.Ssp;
import tools.collections.multi.Sss;
import tools.collections.string.Ls;
import tools.scanner.list.ScanLs;
import tools.structures.graph.node.Node;
import tools.tuple.DS;
import tools.tuple.ID;
import tools.tuple.IIL;
import tools.tuple.IL;
import tools.tuple.IO;
import tools.tuple.IP;
import tools.tuple.LI;
import tools.tuple.LS;
import tools.tuple.OI;
import tools.tuple.OO;
import tools.tuple.PI;
import tools.tuple.PS;
import tools.tuple.Pos;
import tools.tuple.SD;
import tools.tuple.SP;
import tools.tuple.SS;

// Maps by character, double, node..., multimaps and sets of tuples added to complete the API (December 2026).
// Input: words.
public class CGS_NewMaps3 {
	public static void main(String[] args) {
		Ls words = ScanLs.readLine();
		Pos a = new Pos(0, 1), b = new Pos(2, 3);
		Node n1 = new Node(), n2 = new Node();

		Mco<Pos> mco = Mco.of('b', b, 'a', a);
		Moc<Pos> moc = Moc.of(b, 'b', a, 'a');
		System.out.println("Mco/Moc: " + mco + " " + mco.get('a') + " " + moc);
		Mcl mcl = Mcl.of('z', 1L << 40);
		mcl.inc('z');
		mcl.dec('y');
		System.out.println("Mcl: " + mcl + " " + mcl.max() + " " + mcl.min() + " " + mcl.getOrZero('x'));
		Mdi mdi = new Mdi(Ld.of(1.5, 0.5, 1.5));
		System.out.println("Mdi/Mdd/Mds: " + mdi + " " + mdi.max() + " " + Mdd.of(2, 3, 1, 4) + " " + Mds.of(1, "a", 0.5, "b"));
		Mpc mpc = Mpc.of(a, 'a');
		mpc.put(2, 3, 'b');
		Mpb mpb = Mpb.of(a, true);
		System.out.println("Mpc/Mpb: " + mpc + " " + mpc.get(2, 3) + " " + mpb.getOrFalse(a) + mpb.getOrFalse(5, 5));
		System.out.println("Msb/Mic: " + Msb.of("x", true, "y", false) + " " + Mic.of(1, 'a'));
		Mno<String> mno = Mno.of(n2, "n2", n1, "n1");
		Mnd mnd = new Mnd();
		mnd.add(n1, 0.5);
		mnd.add(n1, 1);
		System.out.println("Mno/Mnd/Mns/Msn: " + mno.values() + " " + mnd.getOrZero(n1) + mnd.getOrZero(n2) + " '" + new Mns().getOrEmpty(n1) + "' " + (Msn.of("a", n1).get("a") == n1));

		Mcls mcls = new Mcls();
		Mcsi mcsi = new Mcsi();
		Mclc mclc = new Mclc();
		Mcsc mcsc = new Mcsc();
		Mclo<Pos> mclo = new Mclo<>();
		Mcso<Pos> mcso = new Mcso<>();
		Moso<String, Pos> moso = new Moso<>();
		Mdlp mdlp = new Mdlp();
		Mslb mslb = new Mslb();
		Mpll mpll = new Mpll();
		Mnli mnli = new Mnli();
		Mnsn mnsn = new Mnsn();
		int i = 0;
		for (String w : words) {
			char c = w.charAt(0), d = w.charAt(1);
			int n = w.length();
			Pos p = new Pos(n, i++);
			mcls.add(c, w); mcsi.add(c, n); mclc.add(c, d); mcsc.add(c, d);
			mclo.add(c, p); mcso.add(c, p); moso.add(w, p); mdlp.add(n / 2d, p);
			mslb.add(w, n > 3); mpll.add(new Pos(n, 0), i); mnli.add(n1, i); mnsn.add(n1, n2);
		}
		System.out.println("Mcls/Mcsi: " + mcls + " " + mcsi);
		System.out.println("Mclc/Mcsc: " + mclc + " " + mcsc);
		System.out.println("Mclo/Mcso/Moso: " + mclo + " " + mcso + " " + moso);
		System.out.println("Mdlp/Mslb/Mpll: " + mdlp + " " + mslb + " " + mpll);
		System.out.println("Mnli/Mnsn: " + mnli.values() + " " + mnsn.get(n1).size());

		// remove takes a value, not an index
		Mcli mcli = new Mcli();
		mcli.add('a', 7); mcli.add('a', 0);
		System.out.println("remove: " + mcli.remove('a', 0) + mcli.remove('a', 1) + mcli.remove('b', 0) + " " + mcli + " " + mclc.remove('s', 'o') + mclc.get('s') + " " + moso.remove("sol", new Pos(9, 9)));
		System.out.println("empty: " + mcli.getOrEmpty('z') + mcli.containsKey('z') + " " + mcli.getOrSetEmpty('z') + mcli.containsKey('z'));

		System.out.println("Sid/Sil/Sip: " + Sid.of(new ID(1, 2.5), new ID(1, 0.5), new ID(0, 9), new ID(1, 0.5)).toList() + " " + Sil.of(new IL(2, 1), new IL(1, 5)) + " " + Sip.of(new IP(1, b), new IP(1, a)));
		System.out.println("Siil: " + Siil.of(new IIL(1, 2, 9), new IIL(1, 2, 3), new IIL(1, 0, 5), new IIL(1, 2, 3)).toList());
		System.out.println("Sio/Soi/Soo: " + Sio.of(new IO<>(1, "b"), new IO<>(1, "a"), new IO<>(1, "b")).toList() + " " + Soi.of(new OI<>("b", 1), new OI<>("a", 2), new OI<>("a", 1)).toList()
			+ " " + Soo.of(new OO<>("b", a), new OO<>("a", b), new OO<>("a", a)).toList());
		System.out.println("Sds/Ssd/Sli/Sls: " + Sds.of(new DS(2, "a"), new DS(1, "b")) + " " + Ssd.of(new SD("b", 1), new SD("a", 2)) + " " + Sli.of(new LI(3, 2), new LI(3, 1)) + " " + Sls.of(new LS(3, "b"), new LS(3, "a")));
		System.out.println("Spi/Sps/Ssp/Sss: " + Spi.of(new PI(b, 1), new PI(a, 2)) + " " + Sps.of(new PS(a, "b"), new PS(a, "a")) + " " + Ssp.of(new SP("a", b), new SP("a", a)) + " " + Sss.of(new SS("a", "b"), new SS("a", "a")));
	}
}
