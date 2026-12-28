package tooltests.enumeration;

import tools.enumeration.combinations.BoolCombinations;
import tools.enumeration.combinations.Combinations;

public class CGS_Combinations {
	public static void main(String[] args) {
		Integer[] t = { 0, 1, 2, 3, 4 };
		for (int c: new int[] { 0, 3, 5, 6 }) {
			System.out.println("Combinations of " + c + " among 5");
			for (var l: new Combinations<>(t, c)) System.out.println(l);
		}
		System.out.println("BoolCombinations 5 true, 2 false");
		for (var l: new BoolCombinations(5, 2)) System.out.println(l);
	}
}
