package Rev.PS5;

public class P6 {
	public static void main(String[] args) {
		int[] array = {1, 2, 3, 4, 5, 10};
		int max = Integer.MIN_VALUE;

		for ( int e : array){
			if (e > max){
				max = e;
			}
		}
		System.out.println(max);
	}
}
