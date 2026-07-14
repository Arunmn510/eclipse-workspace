package arrayss;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ZerosAtLast {

	public static void main(String[] args) {

		int[] array = { 11, 55, 22, 0, 0, 33, 44, 0, 0, 44, 00 };
		int[] result = new int[array.length];
		int[] sorts = new int[array.length];
		int a = 0;

		// Arrays.sort(array);

		int temp;
		for (int i = 0; i <= array.length - 1; i++) {
			for (int j = 0; j <= array.length - 1; j++) {

				if (array[i] < array[j]) {

					temp = array[i];
					array[i] = array[j];
					array[j] = temp;
				}
			}
		}

		System.out.println(Arrays.toString(array));

		for (int i = 0; i <= array.length - 1; i++) {
			if (array[i] != 0) {
				result[a++] = array[i];
			}
		}
		for (int j = 0; j <= array.length - 1; j++) {
			if (array[j] == 0) {
				result[a++] = array[j];
			}
		}

		System.out.println(Arrays.toString(result));

//		for (int k = 0; k <= result.length - 1; k++) {
//			int max = 0;
//			int min = 0;
//
//			if (max <= result[k]) {
//
//				min = result[k];
//				max = result[k];
//
//			} else if (min <= result[k]) {
//				min = result[k];
//			}
		// System.out.println(max);
		// System.out.println(min);
		// System.out.println(Arrays.toString(sorts));
		// }

	}

}
