package Loops;

import java.util.Scanner;

public class Q1
{	public static void main(String[] args)
	{
		// Variable
		int sum = 0;
		
		// Object of Scanner
		Scanner scn = new Scanner(System.in);
	
		// Get the number to loop
		try {
			// Header
			System.out.print("Enter Max Natural Number: ");
			
			// Get then integer from the stdin
			int num = scn.nextInt();
	
			// Loop on the num
			for (int index = 1; index <=num; index++)
			{
				sum += index;
			}
		}catch(Exception e){
			// Handle non integer input
			System.out.println("Only Enter Numbers !");
			
			// Close the scanner
			scn.close();
			
			// Exit with EXIT_FAIL
			System.exit(-1);
		}

		// Print the sum 
		System.out.println(sum);

		// Close the scanner
		scn.close();
	}
}