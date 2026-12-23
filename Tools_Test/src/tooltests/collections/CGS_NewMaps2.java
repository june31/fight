package tooltests.collections;

import tools.collections.character.Lc;
import tools.collections.map.Mcc;
import tools.collections.map.Mci;
import tools.collections.map.Mcs;
import tools.collections.map.Milp;
import tools.collections.map.Mio;
import tools.collections.map.Misd;
import tools.collections.map.Misi;
import tools.collections.map.Misl;
import tools.collections.map.Misp;
import tools.collections.map.Miss;
import tools.collections.map.Mlli;
import tools.collections.map.Mlll;
import tools.collections.map.Mllp;
import tools.collections.map.Mlls;
import tools.collections.map.Mlo;
import tools.collections.map.Mlp;
import tools.collections.map.Mlsi;
import tools.collections.map.Mlsl;
import tools.collections.map.Mlss;
import tools.collections.map.Mni;
import tools.collections.map.Mnn;
import tools.collections.map.Moli;
import tools.collections.map.Molo;
import tools.collections.map.Mols;
import tools.collections.map.Moo;
import tools.collections.map.Mop;
import tools.collections.map.Mosi;
import tools.collections.map.Moss;
import tools.collections.map.Mpd;
import tools.collections.map.Mpl;
import tools.collections.map.Mpli;
import tools.collections.map.Mplp;
import tools.collections.map.Mpls;
import tools.collections.map.Mpo;
import tools.collections.map.Mpp;
import tools.collections.map.Mps;
import tools.collections.map.Mpsi;
import tools.collections.map.Mpsp;
import tools.collections.map.Mslp;
import tools.collections.map.Mssp;
import tools.collections.node.Ln;
import tools.collections.pos.Lp;
import tools.collections.string.Ls;
import tools.scanner.list.ScanLs;
import tools.structures.graph.node.Node;
import tools.tuple.Pos;

// Maps and multimaps added to complete the API (December 2026).
// Input: words.
public class CGS_NewMaps2 {
	public static void main(String[] args) {
		Ls words = ScanLs.readLine();
		Pos a = new Pos(0, 1), b = new Pos(2, 3);

		Mio<String> mio = Mio.of(2, "b", 1, "a");
		Mlo<String> mlo = Mlo.of(5L, "c");
		System.out.println("Mio/Mlo/Mlp: " + mio + " " + mlo + " " + Mlp.of(7L, a));
		Moo<Pos, String> moo = Moo.of(b, "b", a, "a");
		Mop<String> mop = Mop.of("p", b);
		System.out.println("Moo/Mop: " + moo + " " + mop);

		Mpd mpd = Mpd.of(b, 1.5);
		mpd.add(a, 2);
		mpd.add(a, 0.5);
		mpd.put(9, 9, 1.5);
		System.out.println("Mpd: " + mpd + " " + mpd.max() + " " + mpd.min() + " " + mpd.getOrZero(8, 8) + " " + mpd.get(0, 1));
		Mpl mpl = Mpl.of(b, 1L << 40);
		mpl.inc(b);
		mpl.dec(a);
		System.out.println("Mpl: " + mpl + " " + mpl.max() + " " + mpl.min());
		Mps mps = Mps.of(a, "a");
		mps.put(2, 3, "b");
		Mpo<Lp> mpo = Mpo.of(a, Lp.of(b));
		System.out.println("Mps/Mpp/Mpo: " + mps + " '" + mps.getOrEmpty(new Pos(7, 7)) + "' " + Mpp.of(a, b).get(0, 1) + " " + mpo);

		Mci mci = new Mci(new Lc(words.join("").toCharArray()));
		System.out.println("Mci: " + mci + " " + mci.max() + " " + mci.getOrZero('z'));
		System.out.println("Mcc/Mcs: " + Mcc.of('(', ')', '[', ']') + " " + Mcs.of('a', "alpha").getOrEmpty('a') + Mcs.of().getOrEmpty('b'));

		Node n1 = new Node(), n2 = new Node();
		Mni mni = new Mni(Ln.of(n2, n1, n2));
		Mnn mnn = Mnn.of(n1, n2);
		System.out.println("Mni/Mnn: " + mni.values() + " " + mni.getOrZero(n2) + " " + (mni.keySet().iterator().next() == n2) + " " + (mnn.get(n1) == n2));

		Milp milp = new Milp();
		Mslp mslp = new Mslp();
		Mpli mpli = new Mpli();
		Mpls mpls = new Mpls();
		Mlli mlli = new Mlli();
		Mlll mlll = new Mlll();
		Mlls mlls = new Mlls();
		Mllp mllp = new Mllp();
		Moli<String> moli = new Moli<>();
		Mols<String> mols = new Mols<>();
		Molo<String, Pos> molo = new Molo<>();
		Misp misp = new Misp();
		Mssp mssp = new Mssp();
		Mpsp mpsp = new Mpsp();
		Mpsi mpsi = new Mpsi();
		Mlsi mlsi = new Mlsi();
		Mlsl mlsl = new Mlsl();
		Mlss mlss = new Mlss();
		Mosi<String> mosi = new Mosi<>();
		Moss<String> moss = new Moss<>();
		int i = 0;
		for (String w : words) {
			int n = w.length();
			Pos p = new Pos(n, 0), k = new Pos(0, n);
			i++;
			milp.add(n, p); mslp.add(w, p); mpli.add(k, i); mpls.add(k, w);
			mlli.add(n, i); mlll.add(n, i); mlls.add(n, w); mllp.add(n, p);
			moli.add(w, i); mols.add(w, w); molo.add(w, p);
			misp.add(n, p); mssp.add(w, p); mpsp.add(k, p); mpsi.add(k, i);
			mlsi.add(n, i); mlsl.add(n, i); mlss.add(n, w);
			mosi.add(w, i); moss.add(w, w);
		}
		System.out.println("Milp/Mslp: " + milp + " " + mslp);
		System.out.println("Mpli/Mpls: " + mpli + " " + mpls);
		System.out.println("Mlli/Mlll/Mlls/Mllp: " + mlli + " " + mlll + " " + mlls + " " + mllp);
		System.out.println("Moli/Mols/Molo: " + moli + " " + mols + " " + molo);
		System.out.println("Misp/Mssp/Mpsp/Mpsi: " + misp + " " + mssp + " " + mpsp + " " + mpsi);
		System.out.println("Mlsi/Mlsl/Mlss/Mosi/Moss: " + mlsi + " " + mlsl + " " + mlss + " " + mosi + " " + moss);

		// remove takes a value, not an index
		System.out.println("remove: " + mlli.remove(5, 3) + " " + mlli.remove(5, 99) + " " + mlli.remove(99, 1) + " " + mlli.get(5L)
			+ " " + molo.remove("sol", new Pos(3, 0)) + " " + molo.get("sol") + " " + mlsi.remove(5, 1) + " " + mlsi.get(5L));
		System.out.println("empty: " + milp.getOrEmpty(77) + milp.containsKey(77) + " " + milp.getOrSetEmpty(77) + milp.containsKey(77));

		// Values typed as Tools collections (they used to be java.util ones)
		Misi misi = new Misi();
		Misl misl = new Misl();
		Misd misd = new Misd();
		Miss miss = new Miss();
		Mplp mplp = new Mplp();
		misi.add(1, 5); misi.add(1, 4);
		misl.add(1, 5); misd.add(1, 0.5); miss.add(1, "x"); mplp.add(a, b); mplp.add(a, a);
		System.out.println("aligned: " + misi.get(1).sum() + " " + misl.getOrEmpty(1).toList() + " " + misd.getOrEmpty(2).toList() + " " + miss.get(1).toList() + " " + mplp.get(a).reversed()
			+ " " + misi.remove(1, 5) + misi);
	}
}
