package Solution;

import java.util.Arrays;

public class ContentChildren {
	public static void main(String[] args) {
		// Inputs
		int[] g = {5, 6, 8, 1};
		int[] s = {1, 3, 5};
		
		// Ouput
		int result = findContentChildren(g, s);
		
		// Print result
		System.out.println(result);
	}
	private static int findContentChildren(int[] childrens, int[] cookies){
		// Sort the childrens and cookies
		Arrays.sort(cookies);
		Arrays.sort(childrens);

		// Set the line
		int child = 0;
		int cookie = 0;

		// Give Cookies 
		while (child < childrens.length && cookie < cookies.length){
			// Give child cookie
			if (cookies[cookie] >= childrens[child]){
				// Call next child
				child++;
			}

			// Throw or grab new cookie
			cookie++;
		}

		// Return satisfied childrens
		return child;
	}
}
