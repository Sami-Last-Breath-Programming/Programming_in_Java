package Loops;

public class Q5 {
	public static void main(String[] args) {
		int n = 120;
		int sum = 0;

		for (; n != 0 ;){
			int digit = n % 10;
			sum += digit;
			n = n/10;
		}
		System.out.println(sum);
	}
}
