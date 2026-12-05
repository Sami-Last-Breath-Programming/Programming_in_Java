package Rev.PS3;

public class P13 {
	public static void main(String[] args) {
		int n = 5;
		for (int i = n; i > 0; i--){
			// Print the spaces
			for (int s = 1; s <= n - i; s++){
				System.out.print("  ");
			}
			// Print the numbers
			for (int j = 1; j <= 2 * i - 1; j++){
				System.out.print("* ");
			}
			System.out.println();
		}
	} 
}
                                   
