package Array;

public class PrintMatrixRC {
	public static void main(String[] args) {
		int[][] matrix = {
			{1, 2, 3, 4},
			{5, 6, 7, 8},
			{9, 10, 11, 12},
			{13, 14, 15, 16}
		};
		
		// Print the top row 
		for (int column = 0; column < matrix[0].length; column++){
			System.out.print(
				(column == 0)? "Top: " + matrix[0][column] + " " 
				:(column == matrix[0].length - 1)? matrix[0][column] + "\n":
				matrix[0][column] + " "
			);
		}

		// Print the bottom row 
		for (int column = 0; column < matrix[matrix.length - 1].length ; column++){
			System.out.print(
				(column == 0)? "Bottom: " + matrix[matrix.length - 1][column] + " "
				:(column == matrix[matrix.length - 1].length - 1)? matrix[matrix.length - 1][column] + "\n":
				matrix[matrix.length - 1][column] + " "
			);
		}

		// Print the left column
		for (int row = 0; row < matrix.length; row++){
			System.out.print(
				(row == 0)? "Left: " + matrix[row][0] + " ":
				(row == matrix.length - 1)? matrix[row][0] + "\n":
				matrix[row][0] + " "
			);
		}

		// Print the right column
		for (int row = 0; row < matrix.length; row++){
			System.out.print(
				(row == 0? "Right: " + matrix[row][matrix[row].length - 1] + " ":
					(row == matrix.length - 1)? matrix[row][matrix[row].length - 1] + "\n":
					matrix[row][matrix[row].length - 1] + " "
				)
			);
		}
	}
}
