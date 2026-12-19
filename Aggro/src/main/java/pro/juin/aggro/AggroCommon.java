package pro.juin.aggro;

import java.nio.file.Path;
import java.util.stream.Collectors;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseResult;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ParserConfiguration.LanguageLevel;
import com.github.javaparser.Problem;
import com.github.javaparser.ast.CompilationUnit;

public class AggroCommon {

	/**
	 * Problem reported by JavaParser 3.25 on '_' used as an unnamed variable (Java 22+).
	 * The syntax tree is nevertheless correct, so this problem is ignored.
	 */
	private static final String UNNAMED_VARIABLE_PROBLEM = "'_' is a reserved keyword.";

	protected static void fail(String text) {
		throw new AggroException(text);
	}

	protected static void fail(String text, Throwable t) {
		throw new AggroException(text + " (" + t + ")", t);
	}

	protected static void fail(Path path, String text) {
		throw new AggroException("In file " + path + ": " + text);
	}

	/**
	 * Parse Java source code. Fail on any syntax error.
	 *
	 * @param code the Java source code, with '\n' line endings
	 * @param origin where the code comes from (for error messages)
	 * @return the compilation unit
	 */
	public static CompilationUnit parse(String code, String origin) {
		ParserConfiguration configuration = new ParserConfiguration().setLanguageLevel(LanguageLevel.JAVA_18);
		ParseResult<CompilationUnit> result = new JavaParser(configuration).parse(code);
		String problems = result.getProblems().stream()
				.filter(p -> !p.getMessage().startsWith(UNNAMED_VARIABLE_PROBLEM))
				.map(Problem::getVerboseMessage)
				.collect(Collectors.joining("\n"));
		if (!problems.isEmpty() || result.getResult().isEmpty()) {
			fail("Could not parse " + origin + ":\n" + problems);
		}
		return result.getResult().get();
	}
}
