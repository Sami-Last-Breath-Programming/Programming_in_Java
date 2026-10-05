package Conditional;

public class Square {
	public static void main(String[] args) {
		final int n = 8;
		
		// Loop over the row 
		for (int row = 1; row <= n; row++)
		{	
			// Loop over the column
			for (int column = 1; column <= n; column++)
			{
				// Print the top and left starts
				if (row == 1 || column == 1|| row == n || column == n){
					System.out.print(" * ");
				}
				else{
					System.out.print("   ");
				}
			}
			System.out.print("\n");
		}
	}
}
