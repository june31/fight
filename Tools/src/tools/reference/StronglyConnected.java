package tools.reference;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

// Nouveau: Doit faire un exercice dessus
// Strongly connected components (Tarjan): groups of nodes that can all reach each other in a directed graph.
// Works with any kind of node: StronglyConnected.find(nodes, n -> n.links) for Node.
public class StronglyConnected {
	private static class State<A> {
		final A node;
		final Iterator<A> links;
		final int index;
		int low;
		boolean closed; // its component is known
		State(A a, Iterator<A> l, int i) { node = a; links = l; index = low = i; }
	}

	// The components are in topological order: a component only links to the following ones.
	public static <A> List<List<A>> find(Collection<A> nodes, Function<A, ? extends Iterable<A>> links) {
		List<List<A>> groups = new ArrayList<>();
		Map<A, State<A>> states = new HashMap<>();
		Deque<State<A>> open = new ArrayDeque<>();
		Deque<State<A>> path = new ArrayDeque<>(); // instead of a recursion, to support long paths
		for (A start: nodes) {
			if (states.containsKey(start)) continue;
			path.push(enter(start, links, states, open));
			while (!path.isEmpty()) {
				State<A> s = path.peek();
				if (s.links.hasNext()) {
					A b = s.links.next();
					State<A> t = states.get(b);
					if (t == null) path.push(enter(b, links, states, open));
					else if (!t.closed) s.low = Math.min(s.low, t.index);
					continue;
				}
				path.pop();
				if (!path.isEmpty()) path.peek().low = Math.min(path.peek().low, s.low);
				if (s.low != s.index) continue;
				List<A> group = new ArrayList<>();
				State<A> t;
				do {
					t = open.pop();
					t.closed = true;
					group.add(t.node);
				} while (t != s);
				Collections.reverse(group);
				groups.add(group);
			}
		}
		Collections.reverse(groups);
		return groups;
	}

	private static <A> State<A> enter(A a, Function<A, ? extends Iterable<A>> links, Map<A, State<A>> states, Deque<State<A>> open) {
		State<A> s = new State<>(a, links.apply(a).iterator(), states.size());
		states.put(a, s);
		open.push(s);
		return s;
	}
}
