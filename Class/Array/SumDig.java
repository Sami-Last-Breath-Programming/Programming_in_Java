package Array;


public class SumDig {
	public static void main(String[] args) {
		// Nested Array 
		int[][] arr = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};

		int inc1 = 0, inc2 = 0;

		// Loop and sum 
		for (int index = 0; index < arr.length; index++){
			// Loop on inner arrays
			for (int index2 = 0; index2 < arr[index].length; index2++){
				switch (index) {
					case 0:
						if (index2 == 0) inc1 += arr[index][index2];
						else if (index2 == 2) inc2 += arr[index][index2];
						break;
					case 1:
						if (index2 == 1) {
							inc1 += arr[index][index2];
							inc2 += arr[index][index2];
						}break;
					case 2:
						if (index2 == 0) inc2 += arr[index][index2];
						else if (index2 == 2) inc1 += arr[index][index2];
						break;
				}
			}
		}

		// Print sum array
		System.out.println(inc1 + ", " + inc2);
	}
}
