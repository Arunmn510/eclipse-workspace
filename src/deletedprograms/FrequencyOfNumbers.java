package deletedprograms;

import java.util.HashMap;
import java.util.Map;

public class FrequencyOfNumbers {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 2, 3, 3, 3, 4, 4, 4, 4 };

		Map<Integer, Integer> frequency = new HashMap<>();

		for (int num : arr) {
			frequency.put(num, frequency.getOrDefault(num, 0) + 1);
		}

		System.out.println("Frequency of numbers: " + frequency);
	}
}
