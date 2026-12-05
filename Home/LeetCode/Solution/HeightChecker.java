package Solution;

import java.util.Arrays;

public class HeightChecker {
	public static void main(String[] args) {
		// Not matched
        int notMatched = 0;

		// Given array
		int[] heights = {1, 1, 4, 2, 1, 3};

        // Reference array
        int[] ref = heights.clone();

        // Sort the ref array
        Arrays.sort(ref);

        // Check on the non match
        for (int index = 0; index < heights.length; index++){
			// Check for not match
			if (ref[index] != heights[index]){
				notMatched++;
			}
		}

		// Print the not matched
		System.out.println(notMatched);
	}
}
