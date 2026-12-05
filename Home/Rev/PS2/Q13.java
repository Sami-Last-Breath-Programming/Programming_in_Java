package Rev.PS2;

public class Q13 {
	public static void main(String[] args) {
		int digits = 123567;
		int count = 0;
		while (digits != 0){
			count++;
			digits /= 10;
		}
		System.out.println(count);
	}
}
