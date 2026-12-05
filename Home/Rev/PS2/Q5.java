package Rev.PS2;

public class Q5 {
	public static void main(String[] args) {
		int sum = 0, num = 256;
		while (num != 0){
			sum += num % 10;
			num /= 10;
		} 
		System.out.println(sum);
	}
}
