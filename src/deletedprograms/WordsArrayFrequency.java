package deletedprograms;

import java.util.HashMap;
import java.util.Map;

public class WordsArrayFrequency {

	public static void main(String[] args) {
		String[] words = { "apple", "banana", "apple", "orange", "banana", "apple" };

		Map<String, Integer> frequency = new HashMap<>();

		for (String word : words) {
			frequency.put(word, frequency.getOrDefault(word, 0) + 1);
		}

		System.out.println("Word frequencies: " + frequency);
	}
}
