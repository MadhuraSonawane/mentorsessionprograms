package StarPattern;

public class StarPattern_simple {

	public static void main(String[] args) {

		for (int line = 1; line <= 5; line++) {

			for (int ast = 1; ast <= line; ast++) {

				System.out.print("* ");

			}
			System.out.println();
		}
	}

}
