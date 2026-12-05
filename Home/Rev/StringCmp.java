package Rev;

public class StringCmp {
	public static void main(String[] args) {
		// Two Strings
		String name1 = "Sami";
		String name2 = "Sami";

		// Two Strings more 
		String name3 = new String("Vyom");
		String name4 = new String("Vyom");

		// Check name1 and name2
		if (name1 == name2){
			System.out.println("Yes");
		}
		
		else{
			System.out.println("No");
		}

		// Check name3 and name4
		if (name3.equals(name4)){
			System.out.println("Yes");
		}
		else{
			System.out.println("No");
		}

	}
}
