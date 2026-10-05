package Conditional;
import java.util.InputMismatchException;
import java.util.Scanner;

// Write the program to extract the digits and store the largest digit

public class largestDigit {
	public static void main(String[] args)
	{
		// Object of scanner
		Scanner scn = new Scanner(System.in);

		// Print the greeting to the standard in
		System.out.print("Enter the Digit: ");

		// Get the number digit
		try{
			int digits = scn.nextInt();
			int largest = Integer.MIN_VALUE;

			while(digits != 0)
			{
				int digit = digits % 10;
				if (digit > largest) largest = digit;
				digits /= 10;
			}

			// Print the digit
			System.out.println("Largest Number is " + largest);
			
		}catch(InputMismatchException e){
			System.out.println("Only Numbers Allowed !: ");
			System.exit(-1);
		}

		// Close the scanner
		scn.close();
	}
}
