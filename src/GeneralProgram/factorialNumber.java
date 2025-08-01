package GeneralProgram;

import java.util.Scanner;

public class factorialNumber {

	public static void main(String[] args) {
		
        Scanner scan =new Scanner(System.in);
		
		System.out.println("pls enter the number");
		
		int num=scan.nextInt();

		int fact=1;
		int i=1;
	    while(num>=i) {
		
         fact =fact*i;
         
          i++;
      
	}
	    System.out.println(fact +" is the factorial of " +num);
}
}
