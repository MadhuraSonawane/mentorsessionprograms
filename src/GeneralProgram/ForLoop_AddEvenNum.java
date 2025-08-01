package GeneralProgram;

import java.util.Scanner;

public class ForLoop_AddEvenNum {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("pls enter the num");
		int num = scan.nextInt();

		int add = 0;

		for (int i = 1; i <= num; i++) {

			if (i % 2 == 0) {

				add = add + i;

			}

		}
		System.out.println(add +" is addition of sum of even numbers upto " +num);

	}

}
