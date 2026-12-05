package Solution;
import java.util.List;

public class MatrixLuckyNumber {
	public static void main(String[] args) {
		// Given Matrix
		int[][] matrix = {
			{1,  10,  4,  2},
			{9,   3,  8,  7},
			{15, 16, 17, 12}
		};

		// Get the lucky number 
		List<Integer> lucky = luckyNumber(matrix);

		// Print the lucky number
		System.out.println(lucky);

	}
	private static List<Integer> luckyNumber(int[][] m){
		// Lucky number
		int luckyNumber = 0;

		// Min elements in row
		int[] min = new int[m.length];

		// Max elements in columns
		int[] max = new int[m[0].length];

		// Loop for min element
		for (int row = 0; row < m.length; row++){
			// Tmp min
			int minElement = Integer.MAX_VALUE;
		
			// Loop over the column
			for (int column = 0; column < m[row].length; column++){
				if (m[row][column] < minElement){
					minElement = m[row][column];
				}
			}
			// Store each row min element
			min[row] = minElement;
		}

		// Loop for the max element
		for (int column = 0; column < m[0].length; column++){
			// Tmp max
			int maxElement = Integer.MIN_VALUE;
			
			// Loop for the row
			for (int row = 0; row < m.length; row++){
				if (m[row][column] > maxElement){
					maxElement = m[row][column];
				}
			}
			// Store each column max element
			max[column] = maxElement;
		}

		// Union of min and min
		for (int e : min){
			for (int e2 : max){
				if (e == e2){
					luckyNumber = e2;
				}
			}
		}
	
		// Return Lucky number
		return (luckyNumber != 0)? List.of(luckyNumber): List.of();
	}
}