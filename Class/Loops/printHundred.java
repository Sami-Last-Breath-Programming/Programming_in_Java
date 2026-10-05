package Loops;

import java.util.Scanner;

public class printHundred
{	public static void main(String[] args)
	{
		// Object of Scanner
		Scanner scn = new Scanner(System.in);

		// Get the number to loop
		try {
			// Header
			System.out.print("Enter Max Range: ");
			
			int num = scn.nextInt();
			
			// Loop on the num
			for (int index = 1; index <=num; index++)
			{
				System.out.println(index);
			}
		}catch(Exception e){
			System.out.println(e);
			scn.close();
			System.exit(-1);
		}

		// Close the scanner
		scn.close();
	}
}