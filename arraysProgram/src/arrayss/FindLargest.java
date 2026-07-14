package arrayss;

public class FindLargest {

	public static void main(String[] args) {

		int[] num = { 1, 22, 33, 44, 5, 99, 8776 };
		int max = num[0];
		int target = 99;

		for (int i = 0; i <= num.length - 1; i++) {

			if (num[i] == target) {
				System.out.println(num[i] + " = found at index = " + i);
			} else {
				System.out.println("not found");
			}
		}

		for (int a : num) {

			if (a > max) {
				max = a;
			}
		}
		System.out.println(max);

	}
}
