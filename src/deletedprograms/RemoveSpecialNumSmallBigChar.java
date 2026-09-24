package deletedprograms;

public class RemoveSpecialNumSmallBigChar {

	public static void main(String[] args) {
		String input = "Hello@123World#!";

		String onlyLower = input.replaceAll("[^a-z]", "");
		String onlyUpper = input.replaceAll("[^A-Z]", "");
		String onlyDigits = input.replaceAll("[^0-9]", "");
		String onlySpecial = input.replaceAll("[a-zA-Z0-9]", "");

		System.out.println("Lowercase: " + onlyLower);
		System.out.println("Uppercase: " + onlyUpper);
		System.out.println("Digits: " + onlyDigits);
		System.out.println("Special chars: " + onlySpecial);
	}
}
