package deletedprograms;

public class RemoveSpaceInString {

	public static void main(String[] args) {
		String input = "  Hello   World  ";
		String noSpaces = input.replaceAll("\\s+", "");

		System.out.println("Original: '" + input + "'");
		System.out.println("Without spaces: '" + noSpaces + "'");
	}
}
