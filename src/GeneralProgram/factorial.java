package GeneralProgram;

import java.util.Scanner;

public class factorial {

	public static void main(String[] args) {
		

	Scanner Scan = new Scanner(System.in);

		System.out.println("please enter the number from 1 o 10");

		long num = Scan.nextInt();

		long fact = 1;
		for (long i=1; i <= num; i++){
			fact = fact * i;

		}
		System.out.println("factorial num: "+fact);
		}
		
	}


