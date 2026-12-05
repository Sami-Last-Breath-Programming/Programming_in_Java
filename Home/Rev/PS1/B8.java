package Rev.PS1;

public class B8 {
	public static void main(String[] args) {
		// Check from 2 to 128
		for (int index = 1; index < 128; index++){
			System.out.println(index + 1 + ": " + isPow2(index + 1));
		}
	}

	private static boolean isPow2(int num){
		return ((num & (num - 1)) == 0) ? true: false;
	}
}
