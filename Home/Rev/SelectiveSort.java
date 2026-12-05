import java.util.Random;

public class SelectiveSort{
    public  static void main(String[] args){
        int numbers[] = new int[10];

		// Object of random class
		Random gen = new Random();

        // Store 10 random numbers in the array
        for (int index = 0; index < 10; index++){
            numbers[index] = gen.nextInt(1, 100);
        }

		// Print orginal array
		System.out.print("Original: " ); printArray(numbers);
		
		// Sort the array using bubble sort 
		int elements = numbers.length;

		// Loop over the lastIndex
		for (int index = 0; index < elements; index++){
			
			// Loop on the index + 1
			for (int index2 = index + 1; index2 < elements; index2++){
				
				// Check for smaller
				if (numbers[index] > numbers[index2]){
					int temp = numbers[index];
					numbers[index] = numbers[index2];
					numbers[index2] = temp;
				}
			}
		}
		// Print the sorted array
		System.out.print("Sorted:  "); printArray(numbers);
	} 
	
	// Helper function to print array in list
	private static void printArray(int array[]){
		// Get the length of array
		int elements = array.length;
		
		// Loop over the array
		for (int index = 0; index < elements; index++){
			System.out.print(
				(index != 0)? (index != elements - 1)? 
				array[index] + ", ": array[index] + " ]\n":
				"[ " + array[index] + ", "
			);
		}
	}
}