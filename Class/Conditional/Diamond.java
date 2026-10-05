package Conditional;

public class Diamond {
	public static void main(String[] args) {
		
		int inc = 1;
		final int MAX_ROW = 12;
		int spaceInc = MAX_ROW * 3;

		// Triangle 
		for (int row = 1; row <= MAX_ROW; row++){
			
			// Print front spaces
			for (int index = 1; index <= spaceInc; index++){
				System.out.print(" ");
			}
			
			// Loop over the column
			for(int column = 1; column <= inc; column++){
				
				// Print starts
				System.out.print("*");
			}

			// Increase the inc
			inc += 2;
			spaceInc -=1;

			// Add new line
			System.out.print("\n");
		}
		
		// Inverted Triangle 
		for (int row = 1; row <= MAX_ROW + 1; row++){
			
			// Print front spaces
			for (int index = spaceInc; index >= 1; index--){
				System.out.print(" ");
			}
			
			// Loop over the column
			for(int column = inc; column >= 1; column--){
				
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
