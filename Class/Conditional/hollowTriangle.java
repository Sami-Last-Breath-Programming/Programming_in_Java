package Conditional;

public class hollowTriangle {
	public static void main(String[] args) {
		int n = 16;
		
		// Loop over the row 
		for (int row = 1, space = n; row <= n; row += 2, space--)
		{	
			// Print the spaces 
			for (int index = 1; index <= space; index++)
			{
				System.out.print( " ");
			}
		
			// Print stars
			for (int column = 1; column <= row; column++)
			{
				if (row == n - 1 || row == n){
					System.out.print("*");		
				}
				else if (column > 1  && column < row){
					System.out.print(" "); 
				}
				else{
					System.out.print("*");
				}
			}

			System.out.print("\n");
		}
	}
}
