package Rev.PS3;

public class P11 {
	public static void main(String[] args) {
		int n = 5;
		for (int i = 1; i <= n; i++){
			// Print the spaces
			for (int s = 1; s <= n - i; s++){
				System.out.print("   ");
			}
			// Print the  stars
			for (int j = 1; j <= i; j++){
				System.out.print(" * ");
			}
			System.out.println();
		}
	}
}
