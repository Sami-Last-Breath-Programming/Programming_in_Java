package Conditional;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Q3 {
	// Scanner obj
	final static Scanner scn = new Scanner(System.in);
	
	public static void main(String[] args) {
		// Main Loop
		while (true)
		{
			// Input bff
			try {
				System.out.print("Enter year to check: ");
				int year = scn.nextInt();
				isLeap(year);
			}
			catch(InputMismatchException e)
			{
				System.out.println("Only Years are allowed !");
				scn.nextLine();
				continue;
			};
		}
	}
	final private static void isLeap(int year)
	{
		if (year % 4 == 0 && year % 100 != 0)
			System.out.println("Leap Year");
		else if (year % 400 == 0)
			System.out.println("Leap Year");
		else
			System.out.println("Not Leap Year");
	}
}
