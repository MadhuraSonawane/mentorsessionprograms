package GeneralProgram;

import java.util.Scanner;

public class floatingNum {

	public static void main(String[] args) {
	
		Scanner scan = new Scanner(System.in);

		System.out.println("pls add floating ");

		float num= scan.nextInt();

		if(num ==0){

		    System.out.println(num +" is postive/zero number");


		}else if(num < 0)
			{

		    System.out.println(num +" is negtive number");
		}
		else {
			
			System.out.println(num +" is negtive number");
			
		}
		}
		
	}


