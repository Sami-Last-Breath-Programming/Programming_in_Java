package Operators;

public class Arithmetic
{
	public static void main(String[] args)
	{
		// Constants
		final int num1 = 100;
		final int num2 = 200;
		
		// Tmp
		int result = 0;

		// Add operator 
		result = num1 + num2;
		System.out.println("Add (+) Operator : " + Integer.toString(result));

		// Sub operator
		result = num2 - num1;
		System.out.println("Sub (-) Operator : " + Integer.toString(result));

		// Mul operator
		result = num1 * num2;
		System.out.println("Mul (*) Operator : " + Integer.toString(result));

		// Div operator
		result = num2 / num1;
		System.out.println("Div (/) Operator : " + Integer.toString(result));

		// Modulo operator 
		result = num2 % num1;
		System.out.println("Mod (%) Operator : " + Integer.toString(result));

		// Precision  of operators
		System.out.println("[(), *, /, %, +, -]");

	}
}