package Array;

import java.util.Arrays;

public class SumNested {
	public static void main(String[] args) {
		// Nested Array 
		int[][] arr = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};

		// Sun Array
		int[] sum = new int[arr.length];

		// Loop and sum 
		for (int index = 0; index < sum.length; index++){
			// Set the tmp sum
			int tmp = 0;
			
			// Loop on inner arrays
			for (int index2 = 0; index2 < arr[index].length; index2++){
				tmp += arr[index][index2];
			}
			// Store in the array
			sum[index] = tmp;
		}

		// Print sum array
		System.out.println(Arrays.toString(sum));
	}
}
