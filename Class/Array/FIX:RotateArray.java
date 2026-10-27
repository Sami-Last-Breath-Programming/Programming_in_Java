package Array;

import java.util.Arrays;

public class RotateArray {
	public static void main(String[] args) {
		// Array Object
		int[] array= {1, 2, 3, 4, 5};

		// Rotate array by 2
		rotateArray(array, 2);

		// Print the rotated array
		System.out.println(Arrays.toString(array));
	}
	private static void rotateArray(int[] array, int times){
		// Handle cases
		if (times < 1 || times >= array.length){
			return;	
		}
		
		// Get the last element
		int tmp = array[array.length - times];

		// Loop over the array from back
		for (int index = array.length - 1; index > 0; index--){
			// Swap the n - 1 number to n
			if (index - times >= 0) array[index] = array[index - times];
		}
		// Add last element to first index
		array[times] = tmp;
	}
}
