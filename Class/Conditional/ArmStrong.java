package Conditional;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ArmStrong {
	
	static int digits = 0;
	static int temp = 0;
	static int sum = 0;
	
	public static void main(String[] args) {
		// Scanner Object
		Scanner scn = new Scanner(System.in);

		// Print the Head
		System.out.print("Enter the number: ");

		// Get the input 
		try{
			digits = scn.nextInt();
			temp = digits;

			// Loop on the digits
			while (temp != 0){
				
				// Get the numbers digit
				int digit = temp % 10;
				
				// d^3 + sum
				sum += digit * digit * digit;

				// pop the lasr digit
				temp /= 10;
			}
			// Check if armstrong
			if (sum == digits){
				System.out.println("Yes it's ArmStrong !");
			}
			else{
				System.out.println("No it's not ArmStrong !");
			}
		}
		catch(InputMismatchException e)
		{
			// Handle the error
			System.out.println("Only Numbers are allowed !");
			scn.close();
			System.exit(-1);
		}

		// Close the scanner
		scn.close();
	}
}
