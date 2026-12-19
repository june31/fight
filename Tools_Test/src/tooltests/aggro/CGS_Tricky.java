package tooltests.aggro;

import tools.scanner.Scan;

// Aggro regression: this class comment contains the words class, interface and record,
// which confused the former line-based analysis.
/**
 * A public class with a javadoc: { "class" }.
 */
@SuppressWarnings("unused")
public class CGS_Tricky {
	static final String TEXT = """
			public class Fake {
			}
			""";

	public record Point(int x, int y) {
		public int norm() { return Math.abs(x) + Math.abs(y); }
	}

	public static void main(String[] args) {
		int x = Scan.readInt();
		int y = Scan.readInt();
		System.out.println(new Point(x, y).norm());
		System.out.print(TEXT);
	}
}

/** Second top-level class of the file. */
class Helper {
}
