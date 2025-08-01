package GeneralProgram;

import java.util.Scanner;

public class IsNumberPalindrome {

	public static void main(String[] args) {
		
     Scanner scan =new Scanner(System.in);
		
		System.out.println("pls enter the number");
		
		int num=scan.nextInt();
		int rem=1;
		int palindrome=num;
		
	    int result=0;
		while(num>0) {           //121
		
		rem=num%10;             //121%10=1  
		
		result=result*10+rem;   //1,
		
		num=num/10;
		
	}
		if(result == palindrome) {
			
			System.out.println(" this num is palindrome");
		}
		
		else {
			System.out.println("this num is not palindrome");
		}

}
}
