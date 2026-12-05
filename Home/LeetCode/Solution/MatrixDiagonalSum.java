package Solution;

public class MatrixDiagonalSum{
	public static void main(String[] args) {
		// Given matrix
		int[][] matrix = {
			{1, 1, 1, 1},
            {1, 5, 2, 1},
            {1, 2, 5, 1},
            {1, 1, 1, 1}
		};

		// Sum the diagonals
		int sum = sumDiagonal(matrix);

		// Print the sum
		System.out.println(sum);
	}
	private static int sumDiagonal(int[][] m){
		// Offsets for the diagonal
		int leftOffset = 0;
		int rightOffset = m[0].length - 1;

		// Sun of diagonal
		int sum = 0;

		// Loop for the left diagonal
		for (int row = 0; row < m.length; row++){
			// Handel one element
            if (m.length < 2){
                return m[row][0];
            }
            
            // Handle same offset
            if (leftOffset == rightOffset){
                sum += m[row][leftOffset];
            }
            else{
                // sum left and right diagonal  
			    sum += m[row][leftOffset] + m[row][rightOffset];
            }

			// Increase the left offset
			leftOffset++;

			// Decrease the right offset
			rightOffset--;
		}
		return sum;
	}
}
