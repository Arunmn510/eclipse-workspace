package deletedprograms;

import java.util.HashMap;
import java.util.Map;

public class HashMapWorking {

	public static void main(String[] args) {
		Map<String, Integer> map = new HashMap<>();

		map.put("Apple", 1);
		map.put("Banana", 2);
		map.put("Cherry", 3);
		map.put("Apple", 4);

		System.out.println("HashMap contents: " + map);

		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
	}
}
