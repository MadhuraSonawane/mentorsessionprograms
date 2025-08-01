package GeneralProgram;

import java.util.Scanner;

public class LargestNumb {

	public static void main(String[] args) {
     Scanner scan =new Scanner(System.in);
		
		System.out.println("pls enter the num ");
		
		int a = scan.nextInt();
		int b = scan.nextInt();
		int c = scan.nextInt();
		int f = scan.nextInt();

		System.out.println(" find out the Largest number");


		if(a>b && a>c && a>f){
			
			System.out.println(a +" is a largest number");
			
		}
		if(b>a && b>c && b>f){
			
			System.out.println(b +" is a largest number");
			
		}
		if(c>b && c>a && c>f){
			
			System.out.println(c +" is a largest number");
			
		}if(f>b && f>c && f>a){
			
			System.out.println(f +" is a largest number");
			
		}
		}
		
	}


