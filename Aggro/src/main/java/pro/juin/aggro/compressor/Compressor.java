package pro.juin.aggro.compressor;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.github.javaparser.ast.CompilationUnit;

import pro.juin.aggro.AggroCommon;

public class Compressor {

	public static Map<String, Clazz> nameToClassMap = new LinkedHashMap<>();
	public static List<SMethod> staticMethods = new ArrayList<>();
	private static List<Entity> allEntities = new ArrayList<>();

	public static String compress(String code, String tools) {
		// Reset state: several aggregations may run in the same JVM (see AggroCheck).
		nameToClassMap = new LinkedHashMap<>();
		staticMethods = new ArrayList<>();
		allEntities = new ArrayList<>();

		CompilationUnit cu = AggroCommon.parse(tools, "tool sources");

		String mainName = "-main-";
		Clazz main = new Clazz(mainName);
		main.content = code;
		main.valid = true;
		nameToClassMap.put(mainName, main);

		// Collect classes and static methods
		cu.accept(new ClassMethodCollector(), null);

		// Collect class content without static methods
		cu.accept(new ClassWithoutStaticCollector(), null);

		allEntities = new LinkedList<>(nameToClassMap.values());
		allEntities.addAll(staticMethods);
		allEntities.remove(0);
		spread(main);

		StringBuilder sb = new StringBuilder();
		for (var c: nameToClassMap.values()) {
			if (c.name.equals(mainName)) sb.append(c.content);
			else if (c.valid) {
				String s = c.content;
				int p = s.lastIndexOf('}');
				var ssb = new StringBuilder();
				for (var m: c.staticMethods) if (m.valid) ssb.append(right(m.content) + '\n');
				sb.append('\n' + shrink(s.substring(0, p) + ssb + "}\n"));
			}
		}
		
		return sb.toString();
	}

	private static void spread(Entity ref) {
		var subs = new ArrayList<Entity>();
		for (var it = allEntities.iterator(); it.hasNext();) {
			var e = it.next();
			boolean longReference = ref.content.contains(e.name) || (e.altName != null && ref.content.contains(e.altName));
			boolean shortReference = e.getClazz() == ref.getClazz() && e.simpleName != null && ref.content.contains(e.simpleName);
			if (longReference || shortReference) {
				e.valid = true;
				subs.add(e);
				it.remove();
			}
		}
		for (var e: subs) spread(e);
	}
	
	private static String right(String code) {
		var sb = new StringBuilder();
		for (var l: code.split("\n")) sb.append("    " + l + '\n');
		return sb.toString();
	}

	private static String shrink(String s) {
		var sb = new StringBuilder();
		for (var l: s.replace("\r", "").split("\n")) {
			if (!l.isEmpty()) {
				int i = 0;
				while (l.charAt(i) == ' ') i++;
				var tsb = new StringBuilder();
				for (int j = 0; j < i/4; j++) tsb.append('\t');
				sb.append(tsb + l.substring(i) + '\n');
			}
		}
		return sb.toString();
	}
}
