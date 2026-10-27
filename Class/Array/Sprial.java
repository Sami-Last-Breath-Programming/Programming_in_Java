package Array;
import java.util.ArrayList;

public class Sprial {
	public static void main(String[] args) {
		// Matrix
		final int[][] matrix = {
			{1, 2, 3, 4},
			{5, 6, 7, 8},
			{9, 10, 11, 12},
		};

		// Object of the array
		final ArrayList<Integer> sprial = new ArrayList<>();

		// Loop on the top
		for (int column = 0; column < matrix[0].length; column++){
			sprial.add(matrix[0][column]);
		}

		// Loop ont the right 
		for (int row = 1; row < matrix.length; row++){
			sprial.add(matrix[row][matrix[row].length - 1]);
		}

		// Loop on the bottom
		for (int column = matrix[matrix.length - 1].length - 2; column >= 0; column--){
			sprial.add(matrix[matrix.length - 1][column]);
		}

		// Loop on the middle
		for (int column = 0; column < matrix[matrix.length - 2].length - 1; column++){
			sprial.add(matrix[matrix.length - 2][column]);
		}

		// Print the array
		System.out.println(sprial);

	}
}
