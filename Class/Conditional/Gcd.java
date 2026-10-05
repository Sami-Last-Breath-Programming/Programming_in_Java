package Conditional;

import java.util.Scanner;

public class Gcd {
	
	static int divider = 0;
	static int divident = 0;
	static int rem = 0;
	
	public static void main(String[] args) {
		// Object of scanner
		Scanner scn = new Scanner(System.in);

		// Get two numbers
		System.out.print("Enter Number 1: ");
		int num1 = scn.nextInt();

		System.out.print("Enter Number 2: ");
		int num2 = scn.nextInt();

		// Check for divider and divident
		if (num1 > num2){
			divider = num1;
			divident = num2;
		}
		else{
			divider = num2;
			divident = num1;
		}

		// Find the Gcd
		while (divider != 0)
		{
			rem = divident % divider;
			divident = divider;
			divider = rem;
		}

		// Print the GCD
		System.out.println("The GCD of " + num1 + " and " + num2 + " is " + divident);

		// Close the scanner
		scn.close();
	}
}
