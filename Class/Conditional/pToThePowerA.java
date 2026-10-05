// Find the p to the power a

package Conditional;

import java.util.Scanner;

public class pToThePowerA {
	public static void main(String[] args) {
		int results = 0;
		
		// Scanner Object
		Scanner scn = new Scanner(System.in);

		// Get the number
		System.out.print("Enter the number: ");
		int num = scn.nextInt();
		results = num;

		// Get the power
		System.out.print("Enter the power: ");
		int pow = scn.nextInt();

		// Get the num ^ pow
		for (int index = 1; index < pow; index++)
		{
			results *= num;
		}

		// Print the result
		System.out.println("The " + num + " ^ " + pow + " = " + results);

		// Close the scanner 
		scn.close();
	}
}
