package Solution;

public class ReverseString {
	public static void main(String[] args) {
		// Given characters array
		char[] str = {'S', 'A', 'M', 'I'};

		// Reverse the characters
		reverseStr(str);

		// Print the characters
		for (char ch : str){
			System.out.print(ch);
		}

		// Add newline
		System.out.println();
	}
	private static void reverseStr(char[] str){
		// Two Pointers
		int p1 = 0;
		int p2 = str.length - 1;

		// Loop on the array
		while (p1 < str.length && p2 >= p1){
			// Swap
			char tmp = str[p1];
			str[p1] = str[p2];
			str[p2] = tmp;

			// Increase and decrease ptrs
			p1++;
			p2--;
		}
	}
}
