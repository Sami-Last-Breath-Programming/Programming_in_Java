package Conditional;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Palindrome {
	
	static int digits = 0;
	static int reversed = 0;
	static int temp = 0;
	
	public static void main(String[] args) {
		// Scanner object
		Scanner scn = new Scanner(System.in);

		// Print the header
		System.out.print("Enter a digit: ");

		// Get input from the stdin
		try{
			digits = scn.nextInt();
			temp = digits;

			// Get the reversed digit
			while (temp != 0 )
			{
				// Extract the digit
				int digit = temp % 10;

				// Store the digit in the reversed
				reversed = (reversed * 10) + digit; 

				// Pop the digit
				temp /= 10;
			}

			// Check both match
			if (digits == reversed){
				System.out.println("Yes, " + digits + " is Palindrome !");
			}
			else{
				System.out.println("No, " + digits + " is Palindrome !");
			}
		}
		catch(InputMismatchException e)
		{
			// Handle the error
			System.out.println("Only Enter Number Digits");
			scn.close();
			System.exit(-1);
		}
		
		// Close the scanner
		scn.close();
	}
}
