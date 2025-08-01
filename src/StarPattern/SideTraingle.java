package StarPattern;

public class SideTraingle {

	public static void main(String[] args) {

		for (int line = 1; line <= 7; line++) {

			for (int ast = 1; ast <= line; ast++) {

				System.out.print("* ");

			}
			System.out.println();

		}

		for (int line = 1; line <= 7; line++) {

			for (int ast = 6; ast >= line; ast--) {

				System.out.print("* ");

			}
			System.out.println();

		}
	}
}
