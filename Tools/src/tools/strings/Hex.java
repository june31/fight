package tools.strings;

public class Hex {
	public static String toHexDownCase(long l) {
		return Long.toHexString(l).toLowerCase();
	}
	
	public static String toHexDownCase(int i) {
		return Integer.toHexString(i).toLowerCase();
	}
	
	public static String toHexUpCase(long l) {
		return Long.toHexString(l).toUpperCase();
	}
	
	public static String toHexUpCase(int i) {
		return Integer.toHexString(i).toUpperCase();
	}
	
	// Also reads back what toHex gives for negative values ("FFFFFFFFFFFFFFFB" is -5).
	public static long toLong(String s) {
		return s.startsWith("-") ? Long.parseLong(s, 16) : Long.parseUnsignedLong(s, 16);
	}
	
	public static int toInt(String s) {
		return s.startsWith("-") ? Integer.parseInt(s, 16) : Integer.parseUnsignedInt(s, 16);
	}
}
