package GeneralProgram;

import java.util.Scanner;

public class ReverseTheDigit {

	public static void main(String[] args) {
		
		
       Scanner scan =new Scanner(System.in);
		
		System.out.println("pls enter the number");
		
		int num=scan.nextInt();
		
		int digit=0;
		int rev=0;
	
		while(num > 0) //567 ==765
		{
		digit=num%10;//
		
		rev=rev*10+digit;     //0*10+
		
		num=num/10;
		
	}
		System.out.println("Reverse of Digit :" +rev);
		

}
}
