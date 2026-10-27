package Array;

import java.util.Scanner;

public class _2DArray {
	public static void main(String[] args){
		// 2d Array 
		int[][] numbers = new int[2][2];

		// Scanner object 
		final Scanner scn = new Scanner(System.in);

		// Fill the array 
		for (int row = 0; row < numbers.length; row++){
			for (int column = 0; column < numbers[row].length; column++){
				// Print the header
				System.out.printf("Row (%d) Column (%d): ", row, column);
				
				// Fill the row and column
				numbers[row][column] = scn.nextInt();
			}
			// Print new line
			System.out.println();
		}
		
		// Close the Scanner
		scn.close();

		// Print the array  
		for (int row = 0; row < numbers.length; row++){
			for (int column = 0; column < numbers.length; column++){
				// Print the row and its column
				System.out.print((column != numbers.length - 1)? numbers[row][column] + ", ": numbers[row][column] + "\n");
			}
		}
	}
}
