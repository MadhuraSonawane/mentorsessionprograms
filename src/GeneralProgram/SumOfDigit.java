package GeneralProgram;

import java.util.Scanner;

public class SumOfDigit {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);

		System.out.println("please enter the number");

		int num = scan.nextInt();

		int rem;
		int result = 0;

		while (num > 0) {          // 12

			rem = num % 10;       // rem =3,2,1

			result +=rem;         // add    result=result+rem;

			num = num / 10;         // 123,12,1

		}

		System.out.println("The sum of digit of num = " + result);
	}

}
