package Conditional;

import java.util.Scanner;


public class Q4 {
	// Constants
	final static char upper[] = {'A', 'Z'};
	final static char lower[] = {'a', 'z'};
	final static char number[] = {'0', '9'};

	// Scanner object 
	final static Scanner scn = new Scanner(System.in);

	public static void main(String[] args) {
		// Main Loop
		while (true)
		{
			// Get the bytes
			try{
				System.out.print("Enter a Digit: ");
				String digit = scn.next();
				checkDigitType(digit);
			}
			catch (Exception e)
			{
				System.out.println(e);
				scn.nextLine();
				continue;
			}
		}
	}
	final private static void checkDigitType(String digit)
	{
		if (digit.charAt(0) >= upper[0] && digit.charAt(0) <= upper[1])
		{
			System.out.println("This is Uppercase Letter !");
		}
		else if (digit.charAt(0) >= lower[0] && digit.charAt(0) <= lower[1])
		{
			System.out.println("This is Lowercase Letter !");
		}
		else if (digit.charAt(0) >= number[0] && digit.charAt(0) <= number[1])
		{
			System.out.println("This is Number !");
		}
		else{
			System.out.println("Unknow letter !");
		}
	}
}
