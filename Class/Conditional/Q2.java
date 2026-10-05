package Conditional;
import java.util.Scanner;

public class Q2 {
	public static void main(String[] args) {
		// Number of days 
		final int days[]  = {
			31, 28, 31, 30, 31, 30, 
			31, 31, 30, 31, 30, 31
		};

		// Scanner object 
		final Scanner scnObj = new Scanner(System.in);

		// Header 
		System.out.print("Enter the Month: ");
		
		// Read the byte
		final int month = scnObj.nextInt();

		// Print the month days
		if (month > 0  && month <= 12)
			System.out.println(days[month - 1]);
		else
			System.out.println("Wrong Month !");

		scnObj.close();;
	}
}
