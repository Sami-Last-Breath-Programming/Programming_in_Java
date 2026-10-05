package Conditional;
import java.util.Scanner;

public class IF_ELSE {
	public static void main(String[] args) {
		// Constants
		final int MAX_NUMBER_LIMIT = 20;
		
		// Scanner object 
		final Scanner scr = new Scanner(System.in);
		
		// Pre Header
		System.out.print("Enter A Number To Check: ");
		
		// Integer input from inBuff
		final int num = scr.nextInt();

		// Check on the number
		if (num > MAX_NUMBER_LIMIT) 
			System.out.println("Number is Greater than 20 !");

		else if (num < MAX_NUMBER_LIMIT) 
			System.out.println("Number is Less than 20 !");
		
		else 
			System.out.println("Number is Equal to 20 !");
	
		// Free the object 
		scr.close();
	}
}
