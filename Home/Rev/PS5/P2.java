package Rev.PS5;

public class P2 {
	public static void main(String[] args) {
		int[][] mat = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};

		int sum = 0;

		for (int i = 0; i < mat.length; i++){
			System.out.print(mat[i][i] + " ");
			sum += mat[i][i];
		}
		System.out.println();
		System.out.println(sum);
	}
}
