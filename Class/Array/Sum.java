package Array;

public class Sum {
	public static void main(String[] args) {
		// Array of 10 numbers
		int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

		// Sum the array
		for (int index = 1; index < numbers.length; index++){
			numbers[0] += numbers[index];
		}

		// Print the result
		System.out.println(numbers[0]);
	
	}
}