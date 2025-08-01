package StarPattern;

public class StarPatternCallingByMethod {

	public static void diomondPattern(int n) {

		n = 5;

		for (int line = 0; line <= n; line++) {

			for (int spc = n; spc >= line; spc--) {

				System.out.print(" ");

			}

			for (int ast = 0; ast <= line; ast++) {

				System.out.print("* ");
			}

			System.out.println();
		}

		for (int line1 = 0; line1 <= n; line1++) {

			for (int spc = 0; spc <= line1; spc++) {

				System.out.print(" ");

			}

			for (int ast = n - 1; ast >= line1; ast--) {

				System.out.print(" *");

			}
			System.out.println();

		}
	}

	public static void main(String[] args) {
		StarPatternCallingByMethod.diomondPattern(5);

	}

}
