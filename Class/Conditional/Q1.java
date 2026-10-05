package Conditional;

public class Q1 {
	public static void main(String[] args) {
		// Constants
		final int a = 10;
		final int b = 5;

		// Comapre
		printHeader();
		cmp(a, b);
		printHeader();
		cmp(b, a);
		printHeader();

		// Check negative
		isNegative(-3);
		printHeader();
		isNegative(4);
		printHeader();

		// Check even
		isEven(32);
		printHeader();
		isEven(3);
		printHeader();
	}
	
	// Func for comparing two numbers
	final private static void cmp(int num1, int num2){
		if (num1 > num2)
			System.out.println("Yes B is Greater than A !");
		else
			System.out.println("No B is not Greater than A !");
	}

	// Func for checking negative
	final private static void isNegative(int num1){
		if (num1 < 0)
			System.out.println("Yes the number is Negative !");
		else
			System.out.println("No the number is not Negative !");
	}

	// Func for checking even
	final private static void isEven(int num1){
		if (num1 % 2 == 0)
			System.out.println("Yes the number is Even !");
		else
			System.out.println("No the number is not Even !");
	}
	
	// Func to print post and pre header
	final private static void printHeader()
	{
		System.out.println("---------------------------------" );
	}

}
