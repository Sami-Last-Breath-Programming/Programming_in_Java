package Rev.PS4;

public class P4 {
	public static void main(String[] args) {
		System.out.println(nPr(5, 6));
		System.out.println(nPr(5, 2));
	}
	private static Long factorial(int num){
		Long result = 1L;
		for (Long i = 1L; i <= num; i++){
			result *= i;
		}
		return result;
	}
	private static Long nPr(int n, int r){
		return factorial(n) / factorial(n - r);
	}
}
