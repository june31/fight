package tooltests.collections;

import tools.collections.float64.Ld;
import tools.collections.int32.L;
import tools.collections.map.Mld;
import tools.collections.map.Mll;
import tools.collections.map.Mls;
import tools.collections.map.Msd;
import tools.collections.map.Msl;
import tools.collections.map.Msld;
import tools.collections.map.Msll;
import tools.collections.map.Mssd;
import tools.collections.map.Mssl;
import tools.mapper.MapLd;
import tools.scanner.Scan;
import tools.scanner.list.ScanLs;

// Maps and mappers added to complete the API (December 2026).
// Input: words; each word is counted (Msl), and its length is recorded per first letter.
public class CGS_NewMaps {
	public static void main(String[] args) {
		var words = ScanLs.readLine();
		Msl counts = new Msl(words);
		System.out.println("Msl: " + counts + " max=" + counts.max() + " getOrZero(zz)=" + counts.getOrZero("zz"));

		Msll lengths = new Msll();
		Mssl distinct = new Mssl();
		Msd total = new Msd();
		Msld halves = new Msld();
		Mssd halvesSet = new Mssd();
		for (String w : words) {
			String k = w.substring(0, 1);
			lengths.add(k, (long) w.length());
			distinct.add(k, (long) w.length());
			total.add(k, w.length() / 2.0);
			halves.add(k, w.length() / 2.0);
			halvesSet.add(k, w.length() / 2.0);
		}
		System.out.println("Msll: " + lengths + " remove=" + lengths.remove("a", 3L) + " -> " + lengths.getOrEmpty("a"));
		System.out.println("Mssl: " + distinct + " empty=" + distinct.getOrEmpty("zz"));
		System.out.println("Msd: " + total + " min=" + total.min());
		System.out.println("Msld: " + halves + " / Mssd: " + halvesSet);

		long big = Scan.readLong();
		Mll mll = Mll.of(big, big + 1);
		Mld mld = Mld.of(big, 0.5);
		Mls mls = Mls.of(big, "big");
		System.out.println("Mll/Mld/Mls: " + mll + " " + mld + " " + mls + " missing='" + mls.getOrEmpty(1L) + "'");

		Ld ld = MapLd.fromL(L.of(1, 2, 3));
		System.out.println("MapLd: " + ld + " " + MapLd.toL(Ld.of(1.4, 1.6, -2.5)) + " " + MapLd.toLl(Ld.of(1e12)) + " " + MapLd.fromLs(MapLd.toLs(ld)));
	}
}
