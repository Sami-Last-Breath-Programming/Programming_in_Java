package Rev.PS5;
import java.util.Arrays;

public class P1{
	public static void main(String[] args) {
		// 2D Array
		int[][] arr = {
			{10, 20, 30},
			{40, 50, 60},
			{70, 80, 90}	
		};

		// Print the 2d array
		for (int i = 0; i < arr.length; i++){
			for (int j = 0; j < arr[i].length; j++){
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

		// Direct print
		System.out.println(Arrays.toString(arr));

		// Special print
		System.out.println(Arrays.deepToString(arr));
	}
}
