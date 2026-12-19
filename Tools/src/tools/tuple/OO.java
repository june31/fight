package tools.tuple;

public class OO<A, B> {
	public A a;
	public B b;
	public OO() {}
	public OO(A a, B b) { this.a = a; this.b = b; }
	public String toString() { return "(" + a + ":" + b + ")"; }
	public int hashCode() {	return Integer.rotateLeft(java.util.Objects.hashCode(a), 16) ^ java.util.Objects.hashCode(b); }
	@SuppressWarnings("unchecked")
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null) return false;
		if (getClass() != obj.getClass()) return false;
		OO<A, B> other = (OO<A, B>) obj;
		return java.util.Objects.equals(a, other.a) && java.util.Objects.equals(b, other.b);
	}
}
