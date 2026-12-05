package Rev.PS3;

public class P7 {
	public static void main(String[] args) {
		for (int num = 1; num <= 100; num++){
			if (num % 7 == 0 && num % 9 == 0){
				System.out.println("Found: " + num);
				break;
			}
		}
	}
}
