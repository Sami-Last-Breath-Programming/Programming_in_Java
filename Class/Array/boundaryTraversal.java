package Array;

import java.util.ArrayList;

public class boundaryTraversal {
	public static void main(String[] args) {
		// Given matrix
		final int[][] matrix = {
			{1, 2, 3, 4},
			{5, 6, 7, 8},
			{9, 10, 11, 12},
			{13, 14, 15, 16}
		};
		
		// Object of arraylist
		final ArrayList<Integer> boundry = new ArrayList<>();

		// Loop on the top
		for (int column = 0; column < matrix.length; column++){
			boundry.add(matrix[0][column]);
		}

		// Loop on the right
		for (int row = 1; row < matrix.length - 1; row++){
			boundry.add(matrix[row][matrix[row].length - 1]);
		}

		// Loop on the bottom
		for (int column = matrix[matrix.length - 1].length - 1; column >= 0; column--){
			boundry.add(matrix[matrix.length -1 ][column]);
		}

		// Loop on the left
		for (int row = matrix.length - 2; row > 0; row--){
			boundry.add(matrix[row][0]);
		}

		// Print the boundry
		System.out.println(boundry);
	}
}
