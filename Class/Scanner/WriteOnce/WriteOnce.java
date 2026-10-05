package WriteOnce;
import java.util.Scanner;
import java.lang.Math;

public class WriteOnce {
	public static void main(String[] args) {
		
		// Object of the scanner
		Scanner scannerObj = new Scanner(System.in);

		// Get the int buff
		int intBuff = scannerObj.nextInt();

		// Get the last absolute last digit and print
		System.out.println(Math.abs(intBuff % 10));

		// free the scanner object 
		scannerObj.close();
	}
}
