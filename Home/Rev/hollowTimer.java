public class hollowTimer{
	public static void main(String[] args) {
		final int MAX_ROW = 4;

		// Inverted Hollow Triangle
		for (int row = MAX_ROW, space = 1; row >= 1; row--, space++){
			
			// Print the Spaces
			for (int index = 1;  index <= space; index++){
				System.out.print("   ");
			}

			// Next stars to print
			int maxStarCol =  2 * row - 1;

			// Print the stars
			for (int column = 1; column <= maxStarCol; column++){
				
				// Handle hollow spaces
				if (row == MAX_ROW){
					System.out.print(" * ");
				}
				else if (column > 1 && column < maxStarCol){
					System.out.print("   ");
				}
				else{
					System.out.print(" * ");
				}
			}
			
			// Add newline
			System.out.println();
		}
		
		// Hollow Triangle
		for (int row = 2, space = MAX_ROW - 1; row <= MAX_ROW; row++, space--){
			
			// Print the Spaces
			for (int index = 1;  index <= space; index++){
				System.out.print("   ");
			}

			// Next stars to print
			int maxStarCol =  2 * row - 1;

			// Print the stars
			for (int column = 1; column <= maxStarCol; column++){
				
				// Handle hollow spaces
				if (row == MAX_ROW ){
					System.out.print(" * ");
				}
				else if (column > 1 && column < maxStarCol){
					System.out.print("   ");
				}
				else{
					System.out.print(" * ");
				}
			}
			
			// Add newline
			System.out.println();
		}
	}
}