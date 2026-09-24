package deletedprograms;

public class PrintOnlyINNames {

	public static void main(String[] args) {
		String[] names = { "India", "USA", "Indonesia", "UK", "Iran", "China" };

		System.out.println("Names starting with 'In':");
		for (String name : names) {
			if (name.startsWith("In")) {
				System.out.println(name);
			}
		}
	}
}
