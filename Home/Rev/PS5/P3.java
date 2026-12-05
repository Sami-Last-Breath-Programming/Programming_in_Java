package Rev.PS5;

import java.util.Arrays;

public class P3 {
	public static void main(String[] args) {
		int[][] mat1 = {
			{1, 4},
			{2, 5},
			{3, 6}
		};
		int[][] mat2 = new int[2][3];
		
		for (int i = 0; i < mat1.length; i++){
			for (int j = 0; j < mat1[i].length; j++){
				mat2[j][i] = mat1[i][j];
			}
		}

		System.out.println(Arrays.deepToString(mat1));
		System.out.println(Arrays.deepToString(mat2));
	}
}
