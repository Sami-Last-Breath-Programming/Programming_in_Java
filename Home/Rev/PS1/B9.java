package Rev.PS1;

public class B9 {
	public static void main(String[] args) {
		for (int index = 0; index < 15; index ++){
			System.out.print(index + 1 + ": ");
			printBinary(index + 1);
		}
	}
	private static void printBinary(int num){
		for (int index = 4; index > 0; index--){
			System.out.print((num >> index - 1) & 1);
		}
		System.out.println();
	}
}
