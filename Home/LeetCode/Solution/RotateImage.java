package Solution;

public class RotateImage {
	public static void main(String[] args) {
		// Given Matrix
		int[][] m = {
			{  5,  1,  9, 11},
			{  2,  4,  8, 10},
			{ 13,  3,  6,  7},
			{ 15, 14, 12, 16}
		};

		//  Print the original matrix
		printMatrix(m);
		
		// Reverse the matrix
		reverse(m);

		// Transpose the martix
		transpose(m);

		// Print the rotated matrix
		printMatrix(m);
	}

	private static void reverse(int[][] m){
		// Loop on the column
		for (int col = 0; col < m[0].length; col++){
			// Two pointers
			int p1 = 0;
			int p2 = m.length - 1;
			
			// Loop on row 
			while (p1 < m.length && p2 >= p1){
				int tmp = m[p1][col];
				m[p1][col] = m[p2][col];
				m[p2][col] = tmp;	

				// Increase and decrease the pointers
				p1++;
				p2--;
			}
		}
	}
	
	private static void transpose(int[][] m){
		// Loop on the row 
		for (int row = 0; row < m.length; row++){
			// Loop on the column
			for (int col = row + 1; col < m[row].length; col++){
				// Transpose
				int tmp = m[row][col];
				m[row][col] = m[col][row];
				m[col][row] = tmp;
			}
		}
	}
	
	private static void printMatrix(int[][] m){
		// Loop on the row 
		for (int[] r : m){
			// Loop on the column
			for (int c : r){
				System.out.printf("%-2d  ", c);
			}
			// Add newline
			System.out.println();
		}
		// Add newline at bottom
		System.out.println();
	}
}
