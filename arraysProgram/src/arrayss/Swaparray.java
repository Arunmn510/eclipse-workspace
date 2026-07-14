package arrayss;

import java.util.*;

public class Swaparray {

	public static void main(String[] args) {

		int arun[] = { 1, 2, 3, 4, 5, 6 };
		int arr[] = new int[arun.length];

		for (int i = 0; i <= arun.length - 1; i+=2) {
			int temp = arun[i];
			arun[i] = arun[i + 1];
			arun[i + 1] = temp;
			//System.out.println(arr[i]);
			System.out.println(arun[i]);
		}
	}
}