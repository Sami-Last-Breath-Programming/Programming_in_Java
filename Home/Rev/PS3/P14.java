package Rev.PS3;

public class P14 {
	public static void main(String[] args) {
		int n = 5;
		for (int i = 1; i <= n; i++){
			// Print Spaces
			for (int s = 1; s <= n - i; s++){
				System.out.print("  ");
			}
			// Print Starts
			for (int j = 1; j <= 2 * i - 1; j++){
				System.out.print("* ");
			}
			System.out.println();
		}
		for (int i = n - 1; i > 0; i--){
			// Print Spaces
			for (int s = 1; s <= n - i; s++){
				System.out.print("  ");
			}
			// Print Starts
			for (int j = 1; j <= 2 * i - 1; j++){
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
