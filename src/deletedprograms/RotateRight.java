package deletedprograms;

import java.util.Arrays;

public class RotateRight {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		int positions = 2;

		for (int i = 0; i < positions; i++) {
			int last = arr[arr.length - 1];
			for (int j = arr.length - 1; j > 0; j--) {
				arr[j] = arr[j - 1];
			}
			arr[0] = last;
		}

		System.out.println("Array after right rotation by " + positions + ": " + Arrays.toString(arr));
	}
}
