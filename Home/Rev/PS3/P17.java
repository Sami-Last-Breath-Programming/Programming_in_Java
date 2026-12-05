package Rev.PS3;

public class P17 {
	public static void main(String[] args) {
		for (int i = 2; i <= 30; i++){
			boolean isPrime = true;
			for (int j = 2; j <= Math.sqrt(i); j++){
				if(i % j == 0){
					isPrime = false;
					break;
				}
			}
			if (isPrime){
				System.out.print(i + " ");
			}
		}
		System.out.println();
	}
}
