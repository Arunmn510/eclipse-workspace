package arraysProgram;

public class TrianglePattern {

	public static void main(String[] args) {

		// for (int i = 5; i >=1; i--) {

		for (int i = 1; i <= 5; i++) {

			for (int j = i; j >= 1; j--) {

				// System.out.print(" ");
				System.out.print(" " + j);

			}
			System.out.println(" ");
			// System.out.println(i);

		}

		
		System.out.println(" ");

		for (int i = 5; i >= 1; i--) {

			for (int j = i; j >= 1; j--) {

				// System.out.print(" ");
				System.out.print(j);

			}
			System.out.println(" ");
			// System.out.println(i);

		}

		System.out.println(" ");

//					for (int i = 1; i <=5; i++) {
//					
//					for (int j = i; j >=1; j--) {

    //	  1
	//   21
	//  321
	// 4321
	//54321
		for (int i = 1; i <= 5; i++) {

			for (int j = 5; j > i; j--) {

				System.out.print(" ");
			}

			for (int j = i; j >= 1; j--) {
				System.out.print(j);
			}

			System.out.println();
			// System.out.println(i);

		}

		
		
		System.out.println(" ");

		for (int i = 5; i >= 1; i--) {

			for (int j = 5; j >= 1; j--) {

				System.out.print("* " + j);
				// System.out.print(j);
			}
			// System.out.println(" ");
			System.out.print(i);

		}

	}

}


//    1
//   21
//  321
// 4321
//54321
