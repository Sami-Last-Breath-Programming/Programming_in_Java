package Array;

import java.util.Scanner;
import java.util.ArrayList;

public class MMM{
	public static void main(String[] args) {
		// Variables
		int sum = 0;
		final ArrayList<Integer> mod = new ArrayList<>();
		
		// Object of scanner
		final Scanner scn = new Scanner(System.in);

		// ArrayList of 10 elements
		final ArrayList<Integer> numbers = new ArrayList<>();

		// Get the numbers from the user
		for (int index = 0; index < 5; index++){
			// Print the header
			System.out.print("Enter Number " + (index + 1) + ": ");

			// Get the number from the stdin
			numbers.add(scn.nextInt());
		}

		// Close the scanner
		scn.close();

		// Mean of list
		for (int index = 0; index < numbers.size(); index++){
			sum += numbers.get(index);
		}

		// Print Results
		System.out.print("\n---------Results---------\n");

		// Print the Mean
		System.out.println("Mean: " + (sum / numbers.size()));

		// Median Of list
		numbers.sort(null);
		
		// Print the Median
		if (numbers.size() % 2 != 0){
			System.out.println("Median: " + numbers.get((numbers.size() - 1) / 2));
		}
		else {
			int middle1 = numbers.size() / 2 - 1;
			int middle2 = numbers.size() / 2; 
			System.out.println("Median: " + numbers.get((middle1 + middle2) / 2));
		}
		
		// Print the Mod
		for (int index = 0; index < numbers.size(); index++){
			boolean lastFound = false;
			
			// Find For each element
			for (int index2 = index + 1; index2 < numbers.size(); index2++){
				if (numbers.get(index) == (numbers.get(index2))){
					if(!lastFound) lastFound = true;
					else break;
				}
			}

			// Store the mod
			if (lastFound){
				mod.add(numbers.get(index));
			}
		}

		// Print mod
		System.out.println("Mod: " + mod);

		// Print Post Header
		System.out.print("-------------------------\n");
	}
}