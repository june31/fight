package tools.reference;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

// Nouveau: Doit faire un exercice dessus
// Topological sort: orders the nodes so that each one comes before those it links to (tasks with prerequisites...).
// Works with any kind of node: TopoSort.sort(nodes, n -> n.links) for Node, TopoSort.sort(L.rangeExc(n), i -> links.get(i)) for indexes.
public class TopoSort {
	// Returns null if there is a cycle. Links to nodes that are not in the collection are ignored.
	public static <A> List<A> sort(Collection<A> nodes, Function<A, ? extends Iterable<A>> links) {
		Map<A, Integer> before = new LinkedHashMap<>(); // number of predecessors not yet sorted
		for (A a: nodes) before.put(a, 0);
		for (A a: before.keySet()) for (A b: links.apply(a)) before.computeIfPresent(b, (_, n) -> n + 1);
		List<A> sorted = new ArrayList<>();
		for (A a: before.keySet()) if (before.get(a) == 0) sorted.add(a);
		for (int i = 0; i < sorted.size(); i++)
			for (A b: links.apply(sorted.get(i)))
				if (before.containsKey(b) && before.merge(b, -1, Integer::sum) == 0) sorted.add(b);
		return sorted.size() == before.size() ? sorted : null;
	}
}
