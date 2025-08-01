package GeneralProgram;

import java.util.Scanner;

public class covertRsintoUSD {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("pls enter the number in RS");
		
		float rupees=scan.nextInt();
		
		double doller =rupees/83;
		
		double usd = rupees/90;
		
		System.out.println(doller);
		System.out.println(usd);
		
	
	}
}
