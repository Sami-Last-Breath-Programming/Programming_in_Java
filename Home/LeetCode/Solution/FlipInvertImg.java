package Solution;

public class FlipInvertImg{
	public static void main(String[] args){
		// Matrix of bytes
		int[][] img = {
			{0, 0, 1, 1},
			{1, 1, 0, 1},
			{1, 1, 1, 0},
			{0, 0, 1, 1}
		};

		// Flip and Invert the bytes
		flipInvertImg(img);

		// Print bytes
		printImg(img);
	}
	private static void flipInvertImg(int[][] m){
		// Loop on rows
		for (int row = 0; row < m.length; row++){
			// Two pointers
			int start = 0;
			int end = m[row].length - 1;

			// Loop until start smaller then end
			while (start <= end){
				// Handle odd colums
				if (start == end){
					// Invert bit
					m[row][start] = 1 ^ m[row][start];
				}
				else{
					// Flip and invert even colums bit
					int tmp = m[row][start];
					m[row][start] = 1 ^ m[row][end];
					m[row][end] = 1 ^ tmp;
				}

				// Increase the start
				start++;
				// Decrease the end
				end--;
			}
		}
	}
	private static void printImg(int[][] m){
		// Loop on rows
		for (int[] row : m){
			// Loop on column
			for (int column : row){
				System.out.print(column + " ");
			}
			// Add newline
			System.out.println();
		}
	} 
}