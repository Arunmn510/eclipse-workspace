package arraysstest;

public class Rotate2TimeRight {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5,6,7,8,9 };
	

		int c = arr.length / 2;
		for (int i = c; i <=arr.length-1; i++) {
			 System.out.print(arr[i]);
		}

			for (int j = 0; j < c; j++) {

				System.out.print(arr[j]);
			}	
		}
	}

