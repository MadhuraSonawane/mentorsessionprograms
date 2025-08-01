package Intw_TrickyQ;

import java.util.Scanner;

public class evenAndOddTest {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a number");
        int num = scan.nextInt();
	    if((num & 1) == 1)
		{

			System.out.println("odd number");
		}else
		{

			System.out.println("even number");
		}

	}

}


//0