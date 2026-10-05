public class Q14 {
	public static void main(String[] args) {
		int a = 6;
		int b = 8;
		if (++a > 6 && b++ < 8 || a > 10) {
			System.out.println("Yes");
		} else {
			System.out.println("No");
		}
		System.out.println(a);
		System.out.println(b);
	}
}
