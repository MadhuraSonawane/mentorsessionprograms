package StarPattern;

public class Diomondpattern {

	public static void main(String[] args) {

		for (int line = 1; line <= 4; line++) {

			for (int spc = 4; spc >= line; spc--) {

				System.out.print(" ");

			}
			for (int ast = 1; ast <= line; ast++) {

				System.out.print("* ");

			}
			System.out.println();

		}

		for (int line = 1; line <= 3; line++) {

			for (int spc = 1; spc <= line; spc++) {

				System.out.print(" ");

			}
			for (int ast = 3; ast >= line; ast--) {

				System.out.print(" *");

			}
			System.out.println();

		}

	}
}
