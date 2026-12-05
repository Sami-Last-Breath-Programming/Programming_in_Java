package Rev.PS4;

public class P6 {
	public static void main(String[] args) {
		System.out.println(reverseNum(125));
		System.out.println(reverseNum(0056));

	}
	private static int reverseNum(int num){
		int tmp = 0;
		while (num > 0){
			int digit = num % 10;
			tmp = tmp * 10 + digit;
			num /= 10;
		}
		return tmp;
	}
}
