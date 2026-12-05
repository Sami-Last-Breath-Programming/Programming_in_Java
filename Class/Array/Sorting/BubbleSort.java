package Array.Sorting;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		// Unsorted array
		int[] arr = {4, 8, 1, 7, 2, 0, 24, 5};

		// Loop on the array
		for (int index = 0; index < arr.length; index++){
			// Main sort loop
			for (int index2 = 0; index2 < arr.length - index; index2++){
				// Check for a swap
				if (index2 + 1 < arr.length && arr[index2] > arr[index2 + 1]){
					// Swap
					int tmp = arr[index2];
					arr[index2] = arr[index2 + 1];
					arr[index2 + 1] = tmp;
				}
			}
		}
		// Print the sorted array
		System.out.println(Arrays.toString(arr));
	}
}
