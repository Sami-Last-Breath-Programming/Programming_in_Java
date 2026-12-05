package Array;

public class PrintTillMax {
	public static void main(String[] args) {
		// Given array
		int[] arr = {12, 5, 32, 8};

		// Get the max element from the array
		int max = getMax(arr);

		// Print till the max element
		for (int e : arr){
			if (e == max){
				System.out.print(e + " ");
				break;
			}
			System.out.print(e + " ");
		}
		// Add new line 
		System.out.println();
	}
	private static int getMax(int[] arr){
		// Max element 
		int m = Integer.MIN_VALUE;

		// Loop on the array
		for (int e : arr){
			if (e > m){
				m = e;
			}
		}
		// Return max
		return m;
	}
}
