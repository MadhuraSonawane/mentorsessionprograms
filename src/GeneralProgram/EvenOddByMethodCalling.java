package GeneralProgram;

import java.util.Scanner;

public class EvenOddByMethodCalling {

	boolean IsEvenOdd(int n) {
           if (n % 2 == 0) {

			System.out.println("this is even number");

			return true;
		} else {

			System.out.println("this is odd number");
			return false;

		}

	}

	public static void main(String[] args) {

		EvenOddByMethodCalling test = new EvenOddByMethodCalling();

		Scanner scan = new Scanner(System.in);

		System.out.println("pls enter the number");

		int num = scan.nextInt();

		boolean result = test.IsEvenOdd(num);

	}

}
