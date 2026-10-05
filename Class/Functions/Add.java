package Functions;

public class Add {
	public static void main(String[] args) {
		System.out.println(sum(5, 5));  				// 10
		System.out.println(sum(sum(5, 5), sum(5, 5)));	// 20
	}
	final private static int sum(int num1, int num2){
		return num1 + num2;
	}
}