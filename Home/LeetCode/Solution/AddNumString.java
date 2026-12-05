// Add two num strings
package Solution;

public class AddNumString {
	public static void main(String[] args) {
		// Two strings numbers
		String num1 = "55";
		String num2 = "555";

		// Sum both
		String result = sumString(num1, num2);

		// Print result
		System.out.println(result);
	}
	private static String sumString(String n1, String n2){		
		// Temps
		String tmp = null;
		int carry = 0;
		
		// Object of String Builder Class
		StringBuilder res = new StringBuilder();
		
		// Set the Largest number as first
		if (n1.length() < n2.length()){
			tmp = n1;
			n1 = n2;
			n2 = tmp;
		}
		// Get the n1, n2 index
		int n1Index = n1.length() - 1;
		int n2Index = n2.length() - 1;

		// Debug
		int i = 1;

		// Sum both
		while (n1Index >= 0 || n2Index >= 0 || carry > 0){
			// Get the digits
			int d1 = (n1Index >= 0)? n1.charAt(n1Index) - '0': 0;
			int d2 = (n2Index >= 0)? n2.charAt(n2Index) - '0': 0;
			
			// Get the sum
			int sum = d1 + d2 +  carry;

			// Debug
			System.out.println("Iteration: " + i + ",\t" + "carry: " + carry);

			// Get carry
			carry = sum / 10;

			// Upadte result
			res.append(sum % 10);

			// Reduce the n1,  n2 index
			n1Index--; n2Index--;

			// Debug
			System.out.println("Iteration: " + i + ",\t" + "res: " + res.toString());
			i++;
		}

		// Return the sumed string
		return res.reverse().toString();
	}
}