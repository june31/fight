package tools.strings;

import java.util.Map;
import java.util.TreeMap;

import tools.collections.string.Ls;

// Nouveau: Doit faire un exercice dessus
// Trie (prefix tree): dictionary of words, with fast searches by prefix (auto-completion, word grids...).
// Can be browsed letter by letter with next, during a DFS on a grid for instance.
public class Trie {
	public final Map<Character, Trie> children = new TreeMap<>();
	public int count = 0; // number of times the word ending here has been added
	public int prefixCount = 0; // number of words starting with this prefix, including itself

	public Trie() {}
	public Trie(Iterable<String> words) { for (String s: words) add(s); }

	public void add(String word) {
		Trie t = this;
		t.prefixCount++;
		for (char c: word.toCharArray()) {
			t = t.children.computeIfAbsent(c, _ -> new Trie());
			t.prefixCount++;
		}
		t.count++;
	}

	// Returns null if no word continues with c.
	public Trie next(char c) { return children.get(c); }

	// Subtree of a prefix, null if no word starts with it
	public Trie find(String prefix) {
		Trie t = this;
		for (int i = 0; i < prefix.length() && t != null; i++) t = t.next(prefix.charAt(i));
		return t;
	}

	public boolean contains(String word) {
		Trie t = find(word);
		return t != null && t.count > 0;
	}

	public int countPrefix(String prefix) {
		Trie t = find(prefix);
		return t == null ? 0 : t.prefixCount;
	}

	// Different words starting with prefix, in alphabetical order
	public Ls words(String prefix) {
		Ls l = new Ls();
		Trie t = find(prefix);
		if (t != null) t.fill(prefix, l);
		return l;
	}

	private void fill(String word, Ls l) {
		if (count > 0) l.add(word);
		for (Map.Entry<Character, Trie> e: children.entrySet()) e.getValue().fill(word + e.getKey(), l);
	}
}
