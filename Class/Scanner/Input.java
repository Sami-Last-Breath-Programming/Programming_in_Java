import java.util.Scanner;

public class Input {

	public static void main(String[] args)
	{
		// Object of scanner
		Scanner objScanner = new Scanner(System.in);

		// Get the String
		String buff = objScanner.next();

		// Ge the integers
		byte byteBuff = objScanner.nextByte();
		short shortBuff = objScanner.nextShort();
		int intBuff = objScanner.nextInt();
		long longBuff = objScanner.nextLong();

		// Get the float
		float floatBuff = objScanner.nextFloat();
		double doubleBuff = objScanner.nextDouble();

		// Print all the Inputs 
		System.out.println(buff);
		System.out.println(byteBuff);
		System.out.println(shortBuff);
		System.out.println(intBuff);
		System.out.println(longBuff);
		System.out.println(floatBuff);
		System.out.println(doubleBuff);

		// free the object
		objScanner.close();
	}

}
