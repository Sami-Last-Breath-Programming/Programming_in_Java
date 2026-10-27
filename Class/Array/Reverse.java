//  Q. Reaverse the array

package Array;
import java.util.Arrays;
import java.util.Random;


public class Reverse {
	public static void main(String[] args) {
		// Random object 
		Random gen = new Random();
		
		// Array of 10 numbers
		int[] number = new int[10];

		// Fill the Array with random numbers
		for (int index = 0; index < number.length; index++){
			number[index] = gen.nextInt(1, 100);
		} 

		System.out.println(Arrays.toString(number));

		// Reverse and print the array
		System.out.print("[ ");
		for (int index = number.length - 1; index >= 0; index--){
			System.out.print((index != 0)? number[index] + ", ": number[index] + " ]\n");
		}

	}
}
