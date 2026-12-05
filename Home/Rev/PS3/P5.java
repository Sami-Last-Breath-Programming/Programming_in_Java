package Rev.PS3;

public class P5 {
	public static void main(String[] args) {
		int n = 5;
		for (int row = 1; row <= n; row++){
			for (int column = 1; column <= row; column++){
				System.out.print(row + " ");
			}
			System.out.println();
		}
	}
}
