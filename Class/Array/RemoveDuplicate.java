package Array;

import java.util.ArrayList;
import java.util.Arrays;

public class RemoveDuplicate {
	public static void main(String[] args) {
		int[] array = {1, 1, 2, 2, 2, 4, 6};
		ArrayList<Integer> remove = new ArrayList<>();

		boolean inArray = true;

		for (int i = 0; i < array.length; i++){
			inArray = false;
			for (int e : remove){
				if (e == array[i]){
					inArray = true;
					break;
				}
			}
			if (!inArray) remove.add(array[i]);
		}
		System.out.println(Arrays.toString(array));
		System.out.println(remove);
	}
	
	
}
