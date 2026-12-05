package Rev.PS1;

public class B4 {
	public static void main(String[] args) {
		int year = 2100;
		boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
		System.out.println(isLeap);
	}
}
