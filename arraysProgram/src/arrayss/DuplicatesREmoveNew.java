package arrayss;

public class DuplicatesREmoveNew {

	public static void main(String[] args) {

		int[] arr = { 10, 20, 10, 30, 20, 40 ,30};

		for (int i = 0; i < arr.length; i++) {

			int j;

			for (j = 0; j < i; j++)
				if (arr[i] == arr[j])
					break;

			if (i == j)
				System.out.print(arr[i] + " ");
		}

	}

}
