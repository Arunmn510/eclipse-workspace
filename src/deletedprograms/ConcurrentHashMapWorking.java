package deletedprograms;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class ConcurrentHashMapWorking {

	public static void main(String[] args) {
		Map<String, Integer> map = new ConcurrentHashMap<>();

		map.put("One", 1);
		map.put("Two", 2);
		map.put("Three", 3);

		System.out.println("ConcurrentHashMap contents: " + map);

		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
	}
}
