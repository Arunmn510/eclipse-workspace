package arraysstest;

public class SwapArray {

	public static void main(String[] args) {

		int arun[] = { 1, 2, 3, 4, 5, 6 };
		int arr[] = new int[arun.length];

		for (int i = 0; i < arun.length - 1; i = i + 2) {
			int temp = arun[i];
			arun[i] = arun[i + 1];
			arun[i + 1] = temp;

		}
		for (int i = 0; i < arun.length; i++) {
			System.out.print(arun[i]);
		}
	}
}
