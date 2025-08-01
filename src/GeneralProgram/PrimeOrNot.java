package GeneralProgram;

import java.util.Scanner;

public class PrimeOrNot {
	public static boolean isPrime(int num) {

		for (int i = 2; i < num; i++) {

			if (num % i == 0) {

				return false;
			}

		}
		return true;

	}

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		System.out.println("pls enter the num");

		int num = scan.nextInt();

		boolean result = isPrime(num);

		if (result) {
			System.out.println("is prime num");
		} else {
			System.out.println("not prime");
		}
	}

	
}