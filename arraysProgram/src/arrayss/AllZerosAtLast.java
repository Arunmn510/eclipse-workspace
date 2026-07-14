package arrayss;

import java.util.Arrays;

public class AllZerosAtLast {

	public static void main(String[] args) {

		int[] arr = { 0, 10, 20, 30, 00, 0, 100, 0, 33, 55, 0, 44, 0, 99, 11 };
		int[] store = new int[arr.length];
		int[] result = new int[arr.length];
		int a = 0;
		int b = 0;

		Arrays.sort(arr);

		for (int j = 0; j <= arr.length - 1; j++) {
			if (arr[j] != 0) {
				store[a++] = arr[j];
			}
		}
		for (int k = 0; k <= arr.length - 1; k++) {
			if (arr[k] == 0) {
				store[a++] = arr[k];
			}
		}

		System.out.println(Arrays.toString(store));

		for (int i = 0; i <= store.length - 1; i++) {
			System.out.print(store[i]);
		}

//		Arrays.sort(arr);
//		
//		for (int n = 0; n <= arr.length - 1; n++) {
//
//			if (arr[n] != 0) {
//
//				result[b++] = arr[n];
//
//			} else if (arr[n] == 0) {
//
//				result[b++] = arr[n];
//
//			}
//		}
//		for (int m : result) {
//
//			System.out.print(m);
//
//		}
	}
}
