package tooltests.strings;

import java.util.Random;
import java.util.TreeSet;

import tools.collections.int32.L;
import tools.collections.string.Ls;
import tools.scanner.Scan;
import tools.strings.KMP;
import tools.strings.Levenshtein;
import tools.strings.LongestCommon;
import tools.strings.Trie;

// Usage and comparison with exhaustive searches. Input: number of random cases.
public class CGS_NewStrings {
	public static void main(String[] args) {
		int nb = Scan.readInt();
		System.out.println("KMP: " + KMP.indexesOf("abababa", "aba") + " " + KMP.period("abcabc") + " " + KMP.period("abca"));
		Trie trie = new Trie(Ls.of("car", "card", "care", "dog", "car"));
		System.out.println("Trie: " + trie.words("car") + " " + trie.countPrefix("car") + " " + trie.contains("ca") + " " + trie.contains("dog"));
		System.out.println("Levenshtein: " + Levenshtein.distance("kitten", "sitting"));
		System.out.println("LongestCommon: " + LongestCommon.subsequence("abcde", "xacye"));

		Random r = new Random(1);
		int diff = 0;
		for (int t = 0; t < nb; t++) {
			String a = word(r, r.nextInt(12)), b = word(r, r.nextInt(7)), p = word(r, 1 + r.nextInt(3));
			L l = new L();
			for (int i = 0; i + p.length() <= a.length(); i++) if (a.startsWith(p, i)) l.add(i);
			if (!l.equals(KMP.indexesOf(a, p))) diff++;
			int period = 0;
			for (int i = a.length(); i > 0; i--) if (a.length() % i == 0 && a.substring(0, i).repeat(a.length() / i).equals(a)) period = i;
			if (KMP.period(a) != period) diff++;
			if (Levenshtein.distance(a, b) != distance(a, b)) diff++;
			int best = 0;
			for (int m = 0; m < 1 << b.length(); m++) {
				String s = "";
				for (int i = 0; i < b.length(); i++) if ((m >> i & 1) == 1) s += b.charAt(i);
				if (included(s, a)) best = Math.max(best, s.length());
			}
			String c = LongestCommon.subsequence(a, b);
			if (c.length() != best || !included(c, a) || !included(c, b)) diff++;
			Ls words = new Ls(r.nextInt(8), _ -> word(r, r.nextInt(4)));
			Trie tr = new Trie(words);
			Ls start = words.filtered(s -> s.startsWith(p));
			if (tr.countPrefix(p) != start.size() || tr.contains(p) != words.contains(p) || !tr.words(p).equals(new Ls(new TreeSet<>(start)))) diff++;
		}
		System.out.println("random: differences=" + diff);
	}

	private static String word(Random r, int n) {
		String s = "";
		for (int i = 0; i < n; i++) s += (char) ('a' + r.nextInt(2));
		return s;
	}

	private static boolean included(String s, String in) {
		int i = 0;
		for (char c: in.toCharArray()) if (i < s.length() && s.charAt(i) == c) i++;
		return i == s.length();
	}

	private static int distance(String a, String b) {
		if (a.isEmpty() || b.isEmpty()) return a.length() + b.length();
		if (a.charAt(0) == b.charAt(0)) return distance(a.substring(1), b.substring(1));
		return 1 + Math.min(distance(a.substring(1), b.substring(1)), Math.min(distance(a, b.substring(1)), distance(a.substring(1), b)));
	}
}
