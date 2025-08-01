package GeneralProgram;

import java.util.Scanner;

public class DivisionNumber {

	public static void main(String[] args) {
		
		Scanner scan =new Scanner(System.in);
		
		System.out.println("pls enter the number");
		
		int number = scan.nextInt();
		
		
		if(number%5==0 && number%11==0 ) {
			
			System.out.println("the number is divisible by 5 and 11");
			
		}
		
		else {
			
			
			System.out.println("the number is not divisible by 5 and 11");
		}
		
		
	}

}
