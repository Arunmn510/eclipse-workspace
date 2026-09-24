package deletedprograms;

public class LargestElements {

	public static void main(String[] args) {
		int[] arr = { 12, 45, 67, 23, 89, 34 };

		int largest = arr[0];
		int secondLargest = Integer.MIN_VALUE;

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr[i] > secondLargest && arr[i] != largest) {
				secondLargest = arr[i];
			}
		}

		System.out.println("Largest element: " + largest);
		System.out.println("Second largest element: " + secondLargest);
	}
}
