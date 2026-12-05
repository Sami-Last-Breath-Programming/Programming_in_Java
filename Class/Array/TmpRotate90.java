package Array;

public class TmpRotate90 {
	public static void main(String[] args) {
		// Matrix
		final int[][] matrix = {
			{1, 2, 3},   
			{4, 5, 6},  
			{7, 8, 9},
		};
		
		// Transpose of matrix
		transpose(matrix);
		
		// Swap the reverse the matrix
		for (int row = 0; row < matrix.length; row++){
			int tmp = matrix[row][matrix.length - 1];
			matrix[row][matrix.length - 1] = matrix[row][0];
			matrix[row][0] = tmp;
		}

		// Print the matrix
		for (int[] row : matrix){
			for (int column : row){
				System.out.print(column + " ");
			}
			System.out.println();
		}
	}
	
	private static void transpose(int[][] arr){
		
	}

}
