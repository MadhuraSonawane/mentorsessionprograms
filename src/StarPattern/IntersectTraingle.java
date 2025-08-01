package StarPattern;

public class IntersectTraingle {

	public static void main(String[] args) {

		for (int line = 1; line <= 5; line++) {

			for (int spc = 1; spc <= line; spc++) {

				System.out.print(" ");

			}
			for (int ast = 5; ast >= line; ast--) {

				System.out.print("* ");

			}
			System.out.println();

		}

		for (int line = 1; line <= 5; line++) {

			for (int spc = 5; spc >= line; spc--) {

				System.out.print(" ");

			}
			for (int ast = 1; ast <= line; ast++) {

				System.out.print("* ");

			}
			System.out.println();

		}
	}
}
