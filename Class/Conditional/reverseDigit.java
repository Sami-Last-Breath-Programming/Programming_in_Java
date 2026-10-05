package Conditional;
import java.util.InputMismatchException;
import java.util.Scanner;

// Write the program to extract and digits and reverse them
public class reverseDigit {
	public static void main(String[] args)
	{	
		// Object of scanner
		Scanner scn = new Scanner(System.in);

		// Print the greeting to the standard in
		System.out.print("Enter the Digit: ");

		// Get the number digit
		try{
			int digits = scn.nextInt();
			int reversed = 0;
			while(digits != 0)
			{
				int digit = digits % 10;
				digits /= 10;
				reversed = (reversed * 10) + digit;  
			}
			System.out.println(reversed);	
		}
		catch(InputMismatchException e){
			System.out.println("Only Numbers Allowed !: ");
			System.exit(-1);
		}
		
		// Close the scanner
		scn.close();
	}
}
