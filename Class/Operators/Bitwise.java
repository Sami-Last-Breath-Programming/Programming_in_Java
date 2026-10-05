package Operators;

public class Bitwise {
	public static void main(String[] args) {
		// Constant 
		final int a = 1, b = 0;
		
		// Bitwise And 
		System.out.println(a & b);

		// Bitwise Or 
		System.out.println(a | b);

		// Bitwise Not
		System.out.println(~a);
		System.out.println(~b);

		// Bitwise XOR
		System.out.println(a ^ b);

		// Left shift
		System.out.println(a << 1);
		System.out.println(b << 1);

		// Signed Right shift
		System.out.println(a >> 1);
		System.out.println(b << 1);

		// Unsigned Right Shift
		System.out.println(a >> 1);
		System.out.println(b << 1);
	}
}