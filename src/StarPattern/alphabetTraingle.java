package StarPattern;

public class alphabetTraingle {

	public static void main(String[] args) {

		for (int line = 1; line <= 5; line++) {

			char ch = 'a';

			for (int ast = 1; ast <= line; ast++) {

				System.out.print(ch + " ");
				ch++;

			}
			System.out.println();
		}

	}
}
