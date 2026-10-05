// Q. Write a java program to input a character. if the character is a 
// alphbet, check it is vowel or consonent, otherwise print "No an alphabet"

package Conditional;

import java.util.Scanner;

public class Q5 {

	// Constants
	final static Character vowels[] = {'a', 'e', 'i', 'o', 'u'}; 
	final static Scanner scn = new Scanner(System.in);

	public static void main(String[] args)
	{
		// Get the bytes
		String digit = scn.next().toLowerCase();

		// Check the vowel
		for (int index = 0; index < vowels.length; index++)
		{
			if (vowels[index] == digit.charAt(0)){
				System.out.println("The Word has Aplhabet and has vowel");
			}	
		}
	}
}
