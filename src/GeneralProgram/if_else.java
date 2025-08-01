
//.Write a program to input any alphabet and check whether it is vowel or consonant

package GeneralProgram;

import java.util.Scanner;

public class if_else {

	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("please enter the char");
		
		char ch= scan.next().charAt(0);
		
		if(ch =='a' || ch =='e' || ch =='i'|| ch =='o' || ch =='A'
				|| ch =='E'|| ch =='I'|| ch =='O'|| ch =='U'	) {
		
		
		System.out.println("this is vowel");}
		else {
			
			System.out.println("this is consonant");
			
		}
	
		
	}

}

