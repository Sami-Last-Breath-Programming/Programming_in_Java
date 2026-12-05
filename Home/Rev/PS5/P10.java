package Rev.PS5;

import java.util.ArrayList;
import java.util.Collections;

public class P10 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(6);
		list.add(5);
		list.add(21);
		list.add(47);
		list.add(100);
		list.remove(2);
		Collections.sort(list);
		System.out.println(list);
	}
}
