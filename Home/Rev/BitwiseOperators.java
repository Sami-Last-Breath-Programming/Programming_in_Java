package Rev;

public class BitwiseOperators {
	public static void main(String[] args) {
		System.out.println(Integer.toBinaryString(5 & 5));			// 5
		System.out.println(Integer.toBinaryString(5 | 4)); 			// 5 
		System.out.println(Integer.toBinaryString(~8)); 			// 7
		System.out.println(Integer.toBinaryString(20 >> 4));  		// 1
		System.out.println(Integer.toBinaryString(-20)); 			// 101100
		System.out.println(Integer.toBinaryString(-20 >>> 2 ));		// 00..11
		System.out.println(Integer.toBinaryString(-20 >> 2));   	// 111011
	}
}
