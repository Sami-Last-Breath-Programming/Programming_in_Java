package Operators;

public class BitwiseShift {
	public static void main(String[] args) {
		// Left shift
		System.out.println(Integer.toBinaryString(0 << 1));
		
		// Right shift
		System.out.println(Integer.toBinaryString(-5 >> 1));
		System.out.println(Integer.toBinaryString(0b101 >> 0));
		System.out.println(Integer.toBinaryString(-4 >>> 1));	
	}
}