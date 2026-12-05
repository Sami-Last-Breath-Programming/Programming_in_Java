package Rev.PS1;

public class B6 {
	public static void main(String[] args) {	
		int num1 = 100;
		int num2 = 5;

		// Using Temp  method 
		int temp = num2;
		num2 = num1;
		num1 = temp;
		System.out.println(num1 + ", " + num2);

		// Using Arithmetic method
		num1 = 100;
		num2 = 5;

		num1 += num2;
		num2 = num1 - num2;
		num1 -= num2;
		System.out.println(num1 + ", " + num2);

		// Using Bitwsie method
		num1 = 100;
		num2 = 5;

		num1 ^= num2;
		num2 = num1 ^ num2;
		num1 ^= num2;
		System.out.println(num1 + ", " + num2);
	}
}
