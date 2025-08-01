package GeneralProgram;

import java.util.Scanner;

public class PrintrverseTable {

	public static void main(String[] args) {
		
		Scanner scan =new Scanner(System.in);
		
		System.out.println("pls enter the number");
		
		int num=scan.nextInt();
		
		int i=10;
		int result;
		
		while(i>=1) {
			 result =num*i;
			 
			 System.out.println(result+"="+num+"x"+i);
			 
			i--;
			
		}
	
	}

}
