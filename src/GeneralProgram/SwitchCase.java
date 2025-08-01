package GeneralProgram;

import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		
	   Scanner scan = new Scanner(System.in);

		System.out.println("pls add day no ");

		int day= scan.nextInt();
		
		switch (day) {
		  case 1:
		    System.out.print("monday");
		    break;
		  case 2:
			  System.out.print("tuesday");
		    break;
		  case 3:
			  System.out.print("wed");
		    break;
		  case 4:
			  System.out.print("thursday");
		    break;
		  case 5:
			  System.out.print("friday");
		    break;
		  case 6:
			  System.out.print("sat");
		    break;
		  case 7:
			  System.out.print("sun");
		   default:{
				  System.out.print("invalid day");
				                                                                                                                                          
		}
		}
	}
}


