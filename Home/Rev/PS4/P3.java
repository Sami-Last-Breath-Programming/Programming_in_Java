package Rev.PS4;

import java.util.ArrayList;
import java.util.Collections;

public class P3 {
	public static void main(String[] args) {
		System.out.println(toBinary(10));
		System.out.println(toBinary(5));
		System.out.println(toBinary(4));
	}
	private static String toBinary(int num){
		String binary  = "";
		ArrayList<Integer> result = new ArrayList<Integer>();
		
		while (num > 0){
			result.add(num % 2);
			num /= 2;
		}
		
		Collections.reverse(result);

		for (int bit : result){
			binary += bit;
		}
		
		return binary;
	}
}
