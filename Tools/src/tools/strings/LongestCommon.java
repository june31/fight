package tools.strings;

// Nouveau: Doit faire un exercice dessus
// Longest common subsequence: characters in the same order in both strings, not necessarily adjacent ("abcde", "ace" -> "ace").
public class LongestCommon {
	public static String subsequence(String a, String b) {
		int[][] t = new int[a.length() + 1][b.length() + 1]; // length for a[i..] and b[j..]
		for (int i = a.length() - 1; i >= 0; i--) for (int j = b.length() - 1; j >= 0; j--)
			t[i][j] = a.charAt(i) == b.charAt(j) ? t[i + 1][j + 1] + 1 : Math.max(t[i + 1][j], t[i][j + 1]);
		StringBuilder sb = new StringBuilder();
		for (int i = 0, j = 0; i < a.length() && j < b.length();) {
			if (a.charAt(i) == b.charAt(j)) {
				sb.append(a.charAt(i++));
				j++;
			} else if (t[i + 1][j] >= t[i][j + 1]) i++;
			else j++;
		}
		return sb.toString();
	}
}
