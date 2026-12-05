package Rev.PS2;

public class Q4 {
	 public static void main(String[] args) {
		int base = 2, expo = 5;
		int result = 1, index = 1;
		while (index <= expo){
			result *= base;
			index++;
		}
		System.out.println(result);
	 }
}
