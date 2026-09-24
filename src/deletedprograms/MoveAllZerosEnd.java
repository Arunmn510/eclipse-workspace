package deletedprograms;

import java.util.Arrays;

public class MoveAllZerosEnd {

	public static void main(String[] args) {
		int[] arr = { 0, 1, 0, 3, 12, 0, 5 };

		int index = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				arr[index++] = arr[i];
			}
		}

		while (index < arr.length) {
			arr[index++] = 0;
		}

		System.out.println("Array after moving zeros: " + Arrays.toString(arr));
	}
}
