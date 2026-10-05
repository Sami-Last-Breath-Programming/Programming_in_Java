package Conditional;

public class doWhile{
	public static void main(String[] args) {
		final int MAX = 10;
		int num = 1;

		// do then loop
		do{

			System.out.print(num + ((num != MAX) ? ", ": " "));
			num++;

		}while(num <= MAX);

		System.out.print("\n");
	}
}