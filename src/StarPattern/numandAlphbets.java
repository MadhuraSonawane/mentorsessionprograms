package StarPattern;

public class numandAlphbets {

	public static void main(String[] args) {

		for (int line = 1; line <= 5; line++) {

			for (int spc = 5; spc >= line; spc--) {

				System.out.print(" ");

			}

			char c = 'a';
			
			int a=1;

			for (int ast = 1; ast <= line; ast++) {

				if (line % 2 == 0) {

					System.out.print(c +" ");
					c++;

				}

				else {

					System.out.print(a + " ");
				}
               a++;
			}
			System.out.println();

		}

	}

}
