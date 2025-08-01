package GeneralProgram;

import java.util.Scanner;

public class Fabonacci_series {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);

		System.out.println("pls enter the num ");

		int num = scan.nextInt();

		int n1 = 0;
		int n2 = 1;

		int i = 1;
		int result = 0;

		System.out.print(n1 + " "); // n1 n2 res
		System.out.print(n2 + " ");

		while (i < num) {
			result = n1 + n2;
			n1 = n2;
			n2 = result;
			i++;

			System.out.print(result + " ");

		}

	}
}
