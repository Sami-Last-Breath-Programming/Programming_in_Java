import java.util.ArrayList;

public class StringNum{
	public static String sum(String num1, String num2){
		// Last carry
		int sum = 0, carry = 0;
		
		// List
		char[] temp = null;
		ArrayList<Character> r = new ArrayList<>();

		// Length of numbers
		int len1 = num1.length();
		int len2 = num2.length();

		// Swap for greatest
		if (len1 < len2){
			int tmp = len1;
			String tmp2 = num1;
			
			// len 
			len1 = len2;
			len2 = tmp;
			
			// ptr
			num1 = num2;
			num2 = tmp2;
		}

		// Loop on the smallest number
		for (int index = len2 - 1, index2 = len1 - 1; index >= 0; index--, index2--){
			// Sum the digit
			sum = (num1.charAt(index2) - '0') + (num2.charAt(index) - '0') + carry;

			// Check for carry
			if (sum / 10 != 0){
				carry = sum / 10;
				sum %= 10;
			}
			else carry = 0;

			// Add char
			r.add(0, Character.valueOf((char)(sum + '0')));
		}

		// Handel left numbers
		int left = len1 - len2;

		// Only add if left
		if (left > 0 && len1 > 1){
			for (int index = left - 1; index >= 0; index--){
				// Add char
				r.add(0, Character.valueOf((char)((num1.charAt(index) - '0') + carry + '0')));
				carry = 0;
			}
		}
		else{
			r.add(0, Character.valueOf((char)(carry + '0')));
		}

		// Convert to char array
		temp = new char[r.size()];

		for (int index = 0; index < r.size(); index++){
			temp[index] = r.get(index);
		}

		// Return sum
		return String.valueOf(temp);
	}

}