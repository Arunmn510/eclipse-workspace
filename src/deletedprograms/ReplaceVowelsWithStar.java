package deletedprograms;

public class ReplaceVowelsWithStar {

	public static void main(String[] args) {
		String input = "Hello World";
		String result = input.replaceAll("[aeiouAEIOU]", "*");

		System.out.println("Original: " + input);
		System.out.println("Modified: " + result);
	}
}
