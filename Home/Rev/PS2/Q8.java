package Rev.PS2;

public class Q8 {
	public static void main(String[] args) {
		checkGrade(97);
		checkGrade(90);
		checkGrade(86);
		checkGrade(72);
		checkGrade(68);
		checkGrade(50);
		checkGrade(1);
	}
	private static void checkGrade(int marks){
		if (marks >= 90){
			System.out.println("A");
		}
		else if (marks >= 75 && marks <= 89){
			System.out.println("B");
		}
		else if (marks >= 50 && marks <= 74){
			System.out.println("C");
		}
		else{
			System.out.println("Fail");
		}
	}
}
