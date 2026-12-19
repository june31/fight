package tooltests.collections;

import tools.collections.bool.Lb;
import tools.collections.character.Lc;
import tools.collections.float64.Ld;
import tools.collections.int32.Si;
import tools.collections.int64.Ll;
import tools.collections.int64.Sl;
import tools.collections.map.Mii;
import tools.collections.map.Mild;
import tools.collections.map.Mod;
import tools.collections.map.Mol;
import tools.collections.multi.Lid;
import tools.collections.multi.Lil;
import tools.collections.multi.Lis;
import tools.collections.multi.Lli;
import tools.collections.multi.Lls;
import tools.collections.multi.Lsd;
import tools.collections.multi.Sii;
import tools.collections.object.Lo;
import tools.collections.pos.Lp;
import tools.scanner.list.ScanLc;
import tools.scanner.list.ScanLds;
import tools.scanner.list.ScanLid;
import tools.scanner.list.ScanLil;
import tools.scanner.list.ScanLli;
import tools.scanner.list.ScanLls;
import tools.scanner.list.ScanLsd;
import tools.scanner.list.ScanLsi;
import tools.tuple.II;
import tools.tuple.IS;
import tools.tuple.Pos;

// API completion (December 2026): new pair lists, scanners, sets, and methods shared by sibling classes.
public class CGS_ApiCompletion {
	public static void main(String[] args) {
		// New pair lists, read with their new scanners.
		Lil lil = ScanLil.readLine();
		Lli lli = ScanLli.readLine();
		Lid lid = ScanLid.readLine();
		Lls lls = ScanLls.readLine();
		System.out.println("Lil: " + lil.sortedUp() + " values=" + lil.longs() + " byValue=" + lil.sortedDownValue().first());
		System.out.println("Lli: " + lli.sortedUp() + " g(-1)=" + lli.g(-1) + " ints=" + lli.integers());
		System.out.println("Lid: " + lid.sortedUpValue() + " subbed(1)=" + lid.subbedFrom(1));
		System.out.println("Lls: " + lls.sortedDown() + " join=" + lls.join(";"));
		System.out.println("ScanLsd: " + ScanLsd.readLine() + " ScanLds: " + ScanLds.readLine());
		System.out.println("ScanLsi.readRaw: " + ScanLsi.readRaw());
		System.out.println("ScanLc: " + ScanLc.readLine().join("-"));

		// Methods now shared by sibling lists.
		Lis lis = new Lis().addIS(2, "b").addIS(1, "a").addIS(2, "b");
		System.out.println("Lis: distinct=" + lis.distinct().size() + " count(i==2)=" + lis.count(e -> e.i == 2) + " last=" + lis.last());
		Lsd lsd = Lsd.of();
		System.out.println("Lsd.of(): " + lsd.size());
		Lb lb = Lb.of(true, false, true);
		boolean first = lb.first();
		System.out.println("Lb: first=" + first + " added=" + lb.added(false) + " filtered=" + lb.filtered(b -> b).size());
		Lp lp = Lp.of(new Pos(2, 1), new Pos(0, 5), new Pos(1, 1));
		System.out.println("Lp sorted: " + lp.sortedUp() + " reversed: " + lp.reversed());
		Lo<String> lo = Lo.of("x", "y", "x");
		System.out.println("Lo: " + lo.distinct() + " " + lo.mapped(String::toUpperCase).join());
		Ll ll = Ll.filled(3, 7L);
		ll.addAll(1L, 2L);
		System.out.println("Ll: " + ll + " index of 9=" + ll.indexOfOrCreate(9) + " -> " + ll);
		Ld ld = Ld.zeros(2);
		ld.addAll(1.5, 1.5);
		System.out.println("Ld: " + ld.counts() + " replaced=" + ld.copy().replace(0, -1));
		Lc lc = new Lc();
		lc.addAll('x', 'y', 'z');
		System.out.println("Lc: " + lc.subbedFrom(-2).join());

		// Maps.
		Mii mii = new Mii();
		mii.inc(3);
		mii.inc(3);
		mii.inc(4);
		System.out.println("Mii: " + mii + " max=" + mii.max() + " min=" + mii.min() + " getOrZero(9)=" + mii.getOrZero(9));
		Mol<String> mol = new Mol<>();
		mol.add("a", 5_000_000_000L);
		mol.inc("a");
		Mod<String> mod = Mod.of("p", 0.5, "q", 2);
		System.out.println("Mol: " + mol + " Mod: " + mod + " max=" + mod.max());
		Mild mild = new Mild();
		mild.getOrSetEmpty(1).add(2.5);
		System.out.println("Mild: " + mild + " empty=" + mild.getOrEmpty(2) + " still " + mild.size() + " key");

		// Sets.
		Sii sii = new Sii();
		sii.add(new II(2, 1));
		sii.add(new II(1, 5));
		sii.add(new II(2, 1));
		System.out.println("Sii: " + sii + " toList=" + sii.toList().size());
		System.out.println("Sl: " + Sl.of(5, 3, 5).sum() + " Si: " + Si.of(3, 1, 3).toList());
		IS ignored = new IS(0, "");
		if (ignored.i != 0) System.out.println();
	}
}
