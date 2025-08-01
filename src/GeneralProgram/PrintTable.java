package GeneralProgram;

import java.util.Scanner;

public class PrintTable {

	public static void main(String[] args) {
		
		
		Scanner scan =new Scanner(System.in);
		
		System.out.println("Please enter the number");
		
		int num=scan.nextInt();
		
		int i=1;
		int result;
		while(i <=10) {
		
		result=num*i;
		System.out.println(result +"="+num+"x"+i);
		i++;
	}

}
}
