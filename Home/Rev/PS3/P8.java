package Rev.PS3;

public class P8 {
	public static void main(String[] args) {
		for(int num = 1; num <= 20; num++){
			if (num % 3 == 0){
				continue;
			}
			System.out.print(num + " ");
		}
		System.out.println();
	}
}
