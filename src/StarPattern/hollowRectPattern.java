package StarPattern;

import java.util.Scanner;

public class hollowRectPattern {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
	System.out.println("Enter number");
		int num=sc.nextInt();                                             //line=2 ast=2
          for (int line = 1; line <=4 ; line++) {  
			for (int ast = 1; ast <=4 ; ast++) { 
				if(line==1 || line==4 || ast==1 || ast==4) { 
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}
	}

	}


