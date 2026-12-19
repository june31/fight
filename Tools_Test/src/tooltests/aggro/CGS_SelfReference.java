package tooltests.aggro;

import java.util.stream.IntStream;

import tools.scanner.Scan;

// Aggro regression: the main class is renamed (here to Solution), including
// the references to its own name (static field, method reference, constructor).
public class CGS_SelfReference {
	static final int FACTOR = 3;

	private final int value;

	CGS_SelfReference(int value) {
		this.value = value;
	}

	static int times(int x) {
		return x * CGS_SelfReference.FACTOR;
	}

	public static void main(String[] args) {
		int n = Scan.readInt();
		System.out.println(IntStream.rangeClosed(1, n).map(CGS_SelfReference::times).sum());
		System.out.println(new CGS_SelfReference(n).value);
	}
}
