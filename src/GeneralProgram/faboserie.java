package GeneralProgram;

import java.util.Scanner;

public class faboserie {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("Please enter the number");

		int num = scan.nextInt();
		int firstnum = 0;
		int Secondnum = 1;

		System.out.print(firstnum +" ");

		while (firstnum + Secondnum <= num) {

			int thirdnum = firstnum + Secondnum;
			firstnum = Secondnum;
			Secondnum = thirdnum;
			System.out.print(thirdnum +" ");

		}

	}

}
