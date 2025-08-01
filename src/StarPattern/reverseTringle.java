package StarPattern;

public class reverseTringle {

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
	}
}
