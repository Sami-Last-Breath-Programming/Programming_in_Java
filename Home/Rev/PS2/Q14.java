package Rev.PS2;

public class Q14 {
	public static void main(String[] args) {
		int num = 17690; int reversed = 0;
		while (num != 0){
			reversed = (reversed * 10) + (num % 10);
			num /= 10;
		}
		System.out.println(reversed);
	}
}
