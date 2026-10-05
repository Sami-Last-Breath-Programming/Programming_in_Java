package Conditional;
public class Fabonacci{
	public static void main(String[] args) {
		int num1 = 0;
		int num2 = 1;
		int temp = 0;
		final int MAX = 10;

		// Header
		System.out.print("[ " + num1 + ", " + num2 + ", ");

		for (int index = 1; index <= MAX; index++)
		{
			temp = num1 + num2;
			System.out.print((index != MAX) ? temp + ", ": temp);
			num1 = num2;
			num2 = temp;
		}
		
		// Post header
		System.out.println(" ]");
	}
}