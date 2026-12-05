package Rev.PS4;

public class P2 {
	private static String checkDigits(int num){
		int tmp = num;
		String result = "";
		while (tmp > 0){
			int digit = tmp % 10;
			if (digit != 0 && num % digit == 0){
				result += digit + " ";
			}
			tmp /= 10;
		}
		
		if (result.isBlank()) result = "No digits ";
		return result;
	}
	public static void main(String[] args) {
		System.out.println(checkDigits(562) + "is in 562");
		System.out.println(checkDigits(12) + "is in 12");
		System.out.println(checkDigits(2446) + "is in 2446");
	}
}
