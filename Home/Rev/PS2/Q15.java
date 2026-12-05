package Rev.PS2;

public class Q15 {
	public static void main(String[] args) {
		int num = 5, fac = 1;
		for ( int index = num; index > 0; index--){
			fac *= index;
		}
		System.out.println(fac);
	}
}
