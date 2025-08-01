package GeneralProgram;

import java.util.Scanner;

public class SumOfDigit_1 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("please enter the number");

		int num = scan.nextInt();
		int rem1 = 1;
		int result1 = 0;
		int rem2 = 1;
		int result2 = 0;

		while (num > 0) {

			rem1 = num % 10;
			result1 += rem1;
			num = num / 10;

		}
		int num2 = result1;

		while (num2 > 0) {

			rem2 = num2 % 10;

			result2 += rem2;

			num2 = num2 / 10;

		}
		System.out.println("The single digit sum of num is: " + result2);
	}
}
