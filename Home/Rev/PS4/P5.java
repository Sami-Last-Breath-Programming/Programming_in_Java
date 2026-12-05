package Rev.PS4;

public class P5{
	public static void main(String[] args){
		System.out.println(toFive(500));
		System.out.println(toFive(121));
		System.out.println(toFive(1004));
	}
	private static int toFive(int num){
		int tmp = 0;
		int place = 1;
		while (num > 0){
			int digit = num % 10;
			if (digit == 0){
				tmp += 5 * place;
			}else{
				tmp += digit * place;
			}
			place *= 10;
			num /= 10;
		}
		return tmp;
	}
}