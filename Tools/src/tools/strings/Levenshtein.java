package tools.strings;

// Nouveau: Doit faire un exercice dessus
// Edit distance: minimum number of insertions, deletions and replacements of one character to change a into b.
public class Levenshtein {
	public static int distance(String a, String b) {
		int[] prev = new int[b.length() + 1];
		for (int j = 0; j < prev.length; j++) prev[j] = j;
		for (int i = 1; i <= a.length(); i++) {
			int[] cur = new int[prev.length];
			cur[0] = i;
			for (int j = 1; j < cur.length; j++)
				cur[j] = Math.min(Math.min(prev[j], cur[j - 1]) + 1, prev[j - 1] + (a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1));
			prev = cur;
		}
		return prev[b.length()];
	}
}
