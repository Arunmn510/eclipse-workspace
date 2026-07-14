package arraysstest;

public class ArraySerach {

	public static int search(int arr[], int x) {

		for (int i = 0; i <= arr.length - 1; i++) {

			if (x == arr[i]) {

				System.out.println(i);
			}
		}

		System.out.println("not found");

		return -1;

	}

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4 };

		search(arr, 36);

	}
}