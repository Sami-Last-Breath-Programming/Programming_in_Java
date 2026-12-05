package Rev.PS3;

public class P6 {
	public static void main(String[] args) {
		int n = 50;
		for (int row = 1; row <= n; row++){
			// Print the spaces
			for (int space = 1; space <= n - row; space++){
				System.out.print(" ");
			}
			// Print the starts
			for (int column = 1; column <= 2 * row - 1 ; column++){
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
