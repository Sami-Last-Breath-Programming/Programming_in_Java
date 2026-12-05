package Rev.PS5;

import java.util.ArrayList;

public class P11 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		for (int i = 1; i <= 20; i++){
			list.add(i);
		}
		int even = 0;
		for (int e : list){
			if (e % 2 == 0){
				System.out.print(e + " ");
				even++;
			}
		}
		System.out.println();
		System.out.println(even);
	}
}
