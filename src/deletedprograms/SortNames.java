package deletedprograms;

import java.util.Arrays;

public class SortNames {

	public static void main(String[] args) {
		String[] names = { "Zara", "Arun", "Bala", "Kiran", "Divya" };

		Arrays.sort(names);

		System.out.println("Sorted names:");
		for (String name : names) {
			System.out.println(name);
		}
	}
}
