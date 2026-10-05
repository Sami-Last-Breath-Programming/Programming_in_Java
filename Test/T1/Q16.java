import java.util.ArrayList;
import java.util.Scanner;

public class Q16 {
	public static void main(String[] args) {
		// Scanner object
		Scanner scn = new Scanner(System.in);

		// Take input
		int sum = 0;
		ArrayList<Integer> subjects = new ArrayList<Integer>();
	
		for (int i = 0; i < 5; ++i)
		{
			try {
				System.out.print("Enter Subject " + (i + 1) + " Marks: ");
				int tmp = scn.nextInt();
				subjects.add(Integer.valueOf(tmp));
				sum += subjects.get(i);

			}
			catch(Exception e){
				System.out.println(e);
				break;
			}
		}

		// Close the Scanner
		scn.close();

		// If subjects exist
		if (!subjects.isEmpty() && sum != 0){
			// Calculate percentage
			double per = (sum / 500.0) * 100.0;
			System.out.println(sum);
			System.out.println(per);

			// Check the percentage
			if (per >= 60)System.out.println("First");
			else if (per >= 45 && per <= 59)System.out.println("Second");
			else if (per >= 33 && per <= 44)System.out.println("Third");
			else System.out.println("Fail");
		}else{
			System.out.println("No subjects marks reached !");
			System.exit(-1);
		}
	}
}