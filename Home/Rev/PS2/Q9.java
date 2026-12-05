package Rev.PS2;

public class Q9 {
	public static void main(String[] args) {
		checkVowel('A');
		checkVowel('a');
		checkVowel('I');
		checkVowel('o');
		checkVowel('Z');
		checkVowel('k');
	}
	private static void checkVowel(char ch){
		// Lower the char
		if (!(ch >= 'a' && ch <= 'z')){
			ch += 32;
		}
		
		// Check for vowel
		if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch =='u'){
			System.out.println("Vowel");
		}
		else{
			System.out.println("Consonant");
		}
	}
}
