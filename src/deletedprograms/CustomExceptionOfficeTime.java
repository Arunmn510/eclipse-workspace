package deletedprograms;

class OfficeTimeException extends Exception {
	public OfficeTimeException(String message) {
		super(message);
	}
}

public class CustomExceptionOfficeTime {

	public static void checkOfficeTime(int hour) throws OfficeTimeException {
		if (hour < 9 || hour > 18) {
			throw new OfficeTimeException("Office hours are between 9 AM and 6 PM.");
		} else {
			System.out.println("You are within office hours.");
		}
	}

	public static void main(String[] args) {
		try {
			checkOfficeTime(20);
		} catch (OfficeTimeException e) {
			System.out.println("Custom exception caught: " + e.getMessage());
		}
	}
}
