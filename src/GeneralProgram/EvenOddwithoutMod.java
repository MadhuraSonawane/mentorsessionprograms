package GeneralProgram;

import java.util.Scanner;

public class EvenOddwithoutMod {

	public static void main(String[] args) {

	Scanner scan = new Scanner(System.in);

	int num = scan.nextInt();

	if((num&1)==1)
	{

		System.out.println("odd");
	}else
	{

		System.out.println("even");
	}

}}