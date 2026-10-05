package Operators;

public class Unary {
	public static void main(String[] args) {
		// Constant``		`
		int num = 10;
		System.out.println(num);

		// Pre Increment 
		int result = num++;
		System.out.println(result);
		result = 0;
		result = num--;
		System.out.println(result);

		// Post Increment
		int result2 = ++num;
		System.out.println(result2);
		result2 = 0;
		result2 = --num;
		System.out.println(result2);

		// Problem 1
		int x = 12;
		int sum = (++x) + (--x) + (x--) + (x++) + (x--);
		System.out.println(sum);

		// Problem 2
		int i = 6; int j = 8;
		int sum2 = (++i) + (i++) - (j++) + (--j) + (++j);
		System.out.println(sum2);
	}
}
