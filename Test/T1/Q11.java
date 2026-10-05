public class Q11 {
	public static void main(String[] args) {
		int i = 5;
		int j = i++ + ++i;
		int k = j-- - --i;
		System.out.println(i);
		System.out.println(j);
		System.out.println(k);
	}
}
