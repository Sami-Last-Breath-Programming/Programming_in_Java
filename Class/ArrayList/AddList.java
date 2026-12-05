package ArrayList;

import java.util.Scanner;
import java.util.ArrayList;

public class AddList {
	public static void main(String[] args) {
		// Object of Scanner
		final Scanner scn = new Scanner(System.in);
		
		// Object of Array list
		final ArrayList<Integer> list = new ArrayList<>();

		// Add elements to the list
		for (int index = 0; index < 5; index++){
			System.out.print("Enter the Number " + (index + 1) + ": ");
			list.add(scn.nextInt());
		}

		// Close the scanner
		scn.close();

		// Print the array using toString
		System.out.println(list.toString());
		
		// Print the list object
		System.out.println(list);
		
		// Loop and print
		for (int index = 0; index < list.size(); index++){
			System.out.println(list.get(index));
		}
	}
}
