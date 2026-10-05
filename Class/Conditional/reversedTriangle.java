// Inefficent

package Conditional;

class reversedTriangle {
	public static void main(String[] args) {
		final int MAX_ROW = 20;
		int inc = MAX_ROW;
		int spaceInc = MAX_ROW;
		
		// Inverted Triangle 
		for (int row = 1; row <= MAX_ROW; row++){
			
			// Print front spaces
			for (int index = spaceInc; index >= 1; index--){
				System.out.print(" ");
			}
			
			// Loop over the column
			for(int column = inc; column >= 0; column--){
				
				// Print starts
				System.out.print("*");
			}

			// Increase the inc
			inc -= 2;
			spaceInc +=1;

			// Add new line
			System.out.print("\n");
		}
	}
	
}