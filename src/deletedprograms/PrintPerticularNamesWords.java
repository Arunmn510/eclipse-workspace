package deletedprograms;

public class PrintPerticularNamesWords {

	public static void main(String[] args) {
		String[] names = { "Arun Kumar", "Bala Singh", "Arun Reddy", "Kiran Kumar" };
		String target = "Arun";

		System.out.println("Names containing '" + target + "':");
		for (String name : names) {
			if (name.contains(target)) {
				System.out.println(name);
			}
		}
	}
}
