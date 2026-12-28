package tools.strings;

import tools.collections.int32.L;

// Nouveau: Doit faire un exercice dessus
// Knuth-Morris-Pratt: finds a pattern in a text in linear time, whatever the repetitions. Also gives the period of a string.
public class KMP {
	// For each position i, length of the longest proper prefix of s that is also a suffix of s[0..i].
	public static int[] borders(String s) {
		int[] t = new int[s.length()];
		for (int i = 1, k = 0; i < t.length; i++) {
			while (k > 0 && s.charAt(i) != s.charAt(k)) k = t[k - 1];
			if (s.charAt(i) == s.charAt(k)) k++;
			t[i] = k;
		}
		return t;
	}

	// Positions of all the occurrences, even if they overlap. The pattern shall not be empty.
	public static L indexesOf(String text, String pattern) {
		L l = new L();
		int[] t = borders(pattern);
		for (int i = 0, k = 0; i < text.length(); i++) {
			while (k > 0 && (k == pattern.length() || text.charAt(i) != pattern.charAt(k))) k = t[k - 1];
			if (text.charAt(i) == pattern.charAt(k)) k++;
			if (k == pattern.length()) l.add(i - k + 1);
		}
		return l;
	}

	// Length of the smallest pattern whose exact repetition gives s ("abcabc" -> 3, "abca" -> 4)
	public static int period(String s) {
		int n = s.length();
		if (n == 0) return 0;
		int p = n - borders(s)[n - 1];
		return n % p == 0 ? p : n;
	}
}
