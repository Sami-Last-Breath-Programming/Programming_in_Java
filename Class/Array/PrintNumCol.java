package Array;

public class PrintNumCol {
	public static void main(String[] args) {
		// Given Number
		int num = 5;

		// Loop over the row 
		for (int row = 1; row <= num; row++){
			// Loop over the column 
			for (int column = 1; column <= row; column++){
				// Print the pattern
				System.out.print(column + " ");
			}
			System.out.println();
		}
	}
}
