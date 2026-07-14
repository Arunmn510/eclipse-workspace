package arrayss;

import java.util.Arrays;

public class HighestNumAtFirstREmainLAST {

	public static void main(String[] args) {

		int[] array = { 11, 55, 22, 0, 0, 33, 44, 0, 0, 44, 99, 00 ,5555};
		int[] result = new int[array.length];
		int[] sorts = new int[array.length];
		int max = 0;
		int a = 0;
		int temp = 0;

		for (int i = 0; i <= array.length - 1; i++) { // array is sorted manually

			for (int j = 0; j <= array.length - 1; j++) {

				if (array[i] < array[j]) {

					temp = array[i];
					array[i] = array[j];
					array[j] = temp;

				}
			}
		}

		for (int i = 0; i <= array.length - 1; i++) { // first find max number

			if (array[i] >= max) {
				max = array[i];

			}
		}

		for (int i = 0; i <= array.length - 1; i++) { // here store max num only
			if (array[i] == max) {
				result[a++] = array[i];
			}
		}
		for (int j = 0; j <= array.length - 1; j++) { // here store remain numbers except max
			if (array[j] != max) {
				result[a++] = array[j];

			}
		}

		System.out.println(max);
		System.out.println(Arrays.toString(result));

		Arrays.sort(result);
		System.out.println(Arrays.toString(result));

//		for (int i = 0; i <= array.length - 1; i++) { 
//			if (array[i] != max && array[i] == max) {
//				result[a++] = array[i];
//				result[a++] = array[i];
//			}
//		}
//		System.out.println(max);
//		System.out.println(Arrays.toString(result));
	}

}
