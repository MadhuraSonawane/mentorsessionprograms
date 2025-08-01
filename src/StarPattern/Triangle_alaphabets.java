package StarPattern;

public class Triangle_alaphabets {

	public static void main(String[] args) {

		for (int line = 1; line <= 5; line++) {

			for (int spc = 5; spc >= line; spc--) {

				System.out.print(" ");

			}
			char c = 'a';

			for (int ast = 1; ast <= line; ast++) {

				if (line % 2 == 0) {
					

					System.out.print("* ");

				} else {

					System.out.print(c + " ");
					
					c++;
				}


				
			}

			System.out.println();

		}
	}
}
