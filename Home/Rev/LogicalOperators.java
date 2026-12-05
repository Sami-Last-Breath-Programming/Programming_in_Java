package Rev;

public class LogicalOperators {
	public static void main(String[] args) {
		int num1 = 15;
		int num2 = 5;
		
		boolean b1 = (num1 < num2) && (++num1 > num2);
		boolean b2 = (num1 < num2) & (++num1 > num2);
		System.out.println(b1 + "\n" + b2 + "\n" + num1);

		boolean b3 = !(num1 < num2) || (num2 < num1 ) && (num1 > num2);
		System.out.println(b3);
	}
}
