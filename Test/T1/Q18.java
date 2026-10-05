import java.util.Scanner;

public class Q18 {
	public static void main(String[] args) {
		//  Object of Scanner class
		Scanner scn = new Scanner(System.in);

		// Get the input
		System.out.println("Enter Sides: ");
		int a = scn.nextInt();
		int b = scn.nextInt();
		int c = scn.nextInt();

		// Close the Scanner
		scn.close();

		// Check the sides
		if (((a + b) > c) && ((b  + c) > a) && ((a + c) > b)){
			
			// Check cases
			if (a  == b && b == c){
				System.out.println("Equilateral");
			}else if ( a == b || b == c || c == a){
				System.out.println("Isosceles");
			}
			else{
				System.out.println("Scalene");
			}

		}else{
			System.out.println("Not a Valid Triangle");
		}
	}
}
