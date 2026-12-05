import java.util.Arrays;
import java.util.Random;

public class BubbleSort {
	public static void main(String[] args) {

		final int MIN = 1 , MAX = 100;
		int[] numbers = new int[10];

		// Object of Random Class
		Random gen = new Random();

		// Fill the array with random numbers
		for (int index = 0; index < numbers.length; index++){
			numbers[index] = gen.nextInt(MIN, MAX);
		}

		// Print the unsorted array
		System.out.println("UnSorted: " + Arrays.toString(numbers));
		
		//		Bubble Sort Logic 		//
		
		// Loop till the lastIndex
		for (int index = 0; index < numbers.length; index++){
			// Flag
			boolean isSorted = false;

			// Loop till the lastIndex - 1
			for (int index2 = 0; index2 < numbers.length - 1 - index; index2++){
				
				// Compare elements side by side
				if (numbers[index2] > numbers[index2 + 1]){
					
					// Swap the numbers
					int temp = numbers[index2];
					numbers[index2] = numbers[index2 + 1];
					numbers[index2 + 1] = temp;

					// Set the falg
					isSorted = false;
				}
				else isSorted = true;
			}

			// Check if sorted 
			if (isSorted) break;
		}
		
		// Print the sorted array
		System.out.println("Sorted:   " + Arrays.toString(numbers));
	}
}
