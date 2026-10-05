package Operators;

public class Assignment {
	public static void main(String[] args) {
		// Tmp
		int tmp = 12;
		
		// Assignment
		int num = tmp;	
		System.out.println("Value of the num is: " + Integer.toString(num));

		// Add
		num += tmp;
		System.out.println("Value of the num is: " + Integer.toString(num));

		// Sub
		num -= tmp;
		System.out.println("Value of the num is: " + Integer.toString(num));

		// Mul
		num *= tmp;
		System.out.println("Value of the num is: " + Integer.toString(num));

		// Div
		num /= tmp;
		System.out.println("Value of the num is: " + Integer.toString(num));

		// Modulo
		num %= tmp;
		System.out.println("Value of the num is: " + Integer.toString(num));

	}
}
