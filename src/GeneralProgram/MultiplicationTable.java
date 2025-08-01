package GeneralProgram;

import java.util.Scanner;

public class MultiplicationTable {

	public static void main(String[] args) {
		
		Scanner scan =new Scanner(System.in);
		
		System.out.println("pls enter input number from 1 to 10");
		 
		int num=scan.nextInt();
		
		for(int i=1;i<=10;i++) {
			
			System.out.println(num*i);
			
		}
		
	}

}
