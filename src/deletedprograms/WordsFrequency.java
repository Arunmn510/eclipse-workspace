package deletedprograms;

import java.util.HashMap;
import java.util.Map;

public class WordsFrequency {

	public static void main(String[] args) {
		String sentence = "apple banana apple orange banana apple";
		String[] words = sentence.split(" ");

		Map<String, Integer> frequency = new HashMap<>();

		for (String word : words) {
			frequency.put(word, frequency.getOrDefault(word, 0) + 1);
		}

		System.out.println("Word frequencies: " + frequency);
	}
}
