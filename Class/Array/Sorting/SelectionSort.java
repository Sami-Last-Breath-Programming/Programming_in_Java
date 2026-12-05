package Array.Sorting;

import java.util.Arrays;

public class SelectionSort {
	public static void main(String[] args) {
		// Unsorted array
		int[] arr = {6, 12, 11, 7, 5};

		// Length of array
		int len = arr.length;
		
		// Loop till len
		for (int index  = 0; index < len - 1; index++){
			// Smallest index
			int small = index;
			
			// Loop from index + 1 till len
			for (int index2 = index + 1; index2 < len; index2++){
				// Check for smaller
				if (arr[index2] <  arr[small]){
					// Update small index
					small = index2;
				}
			}

			// Swap smallest element 
			if (small != index){
				int tmp = arr[index];
				arr[index] = arr[small];
				arr[small] = tmp;
			}
		}
		// Print the array
		System.out.println(Arrays.toString(arr));

	}
}
