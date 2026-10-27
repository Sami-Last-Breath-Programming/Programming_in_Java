package Array;

public class Even {
	public static void main(String[] args) {
		// Array of numbers
		int[] number = new int[10];

		// Store the numbers from 10 - 100
		for (int index = 0; index < number.length; index++){
			number[index] = index + 1;
		}

		// Print the header
		System.out.print("[ ");
		
		// Print the even numbers from the array
		for (int index = 0; index < number.length; index++){
			if (number[index] % 2 == 0){
				System.out.print((index != number.length - 1)? number[index] + ", ": number[index] + " ]\n");
			}
		}
	}
}
