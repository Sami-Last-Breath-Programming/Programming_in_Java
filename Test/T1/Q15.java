import java.util.Scanner;

public class Q15 {
	public static void main(String[] args) {
		// Object of the Scanner class
		Scanner snc = new Scanner(System.in);

		// Print the header
		System.out.print("Students Marks: ");

		// Get the bytes
		try {
			int marks = snc.nextInt();
			// Check the pass or fail
			if (marks >= 33)System.out.println("Pass");
			else System.out.println("Fail");
		}
		catch (Exception e) {System.out.println(e);}

		// Close the scanner
		snc.close();
	}
}
