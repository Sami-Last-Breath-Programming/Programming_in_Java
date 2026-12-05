package Rev.PS4;

public class P1{
	public static void main(String[] args) {
		if (isDeter(506)){
			System.out.println("Yes");
		}else{
			System.out.println("No");
		}

		if (isDeter(534)){
			System.out.println("Yes");
		}else{
			System.out.println("No");
		}

	}
	private static boolean isDeter(int num){
		num /= 10;
		return ((num % 10) == 0) ? true : false;
	}
}
