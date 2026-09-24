package deletedprograms;

import java.util.Arrays;

public class RotateArrayLeft {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		int positions = 2;

		for (int i = 0; i < positions; i++) {
			int first = arr[0];
			for (int j = 0; j < arr.length - 1; j++) {
				arr[j] = arr[j + 1];
			}
			arr[arr.length - 1] = first;
		}

		System.out.println("Array after left rotation by " + positions + ": " + Arrays.toString(arr));
	}
}
