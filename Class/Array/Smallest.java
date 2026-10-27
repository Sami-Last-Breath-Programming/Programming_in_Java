package Array;

public class Smallest {
	public static void main(String[] args) {
		
		// Constant
		int smallest = Integer.MAX_VALUE;
		
		// Array of 10 numbers
		int[] numbers = {1, 20, 40, 55, 76, 22, 92};

		// Get the largest number from the array
		for (int number : numbers){
			
			// Check if number is greater
			if (number < smallest){
				smallest = number;
			}
		}
		// Print the greatest number
		System.out.println(smallest);
	}
}
