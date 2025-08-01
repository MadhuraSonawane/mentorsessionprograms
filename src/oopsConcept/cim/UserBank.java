package oopsConcept.cim;

import java.util.Scanner;

public class UserBank {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		ATM account = new ATM();

		ATM account1 = new ATM();
		account.setAccNaccountNumber("5436");
		account.setBalance(3000);
		account.setPin(333);
		account1.setBalance(200);

		System.out.println("entre atm pin");

		int entrpin = scan.nextInt();

		if (account.authentiPin(entrpin)) {

			System.out.println("login succuessfully");
			System.out.println("Your Acoount no is " + account.getAccNaccountNumber());
			System.out.println("Account balance" + account.getBalance());

			// deposite

			System.out.println("enter amount of deposite");
			double depositeamount = scan.nextDouble();
			account.deposite(depositeamount);
			System.out.println("updated balance" + account.getBalance());

			// withdraw

			System.out.println("enter amount of withdrwa");
			double withdrwaamount = scan.nextDouble();
			account.withdraw(withdrwaamount);
			System.out.println("updated balance" + account.getBalance());

			System.out.println("enter amount of deposite");
			double depositeamount2 = scan.nextDouble();
			account.deposite(depositeamount2);
			System.out.println("updated balance" + account.getBalance());

			// withdraw

			System.out.println("enter amount of withdrwa");
			double withdrwaamount2 = scan.nextDouble();
			account.withdraw(withdrwaamount2);
			System.out.println("updated balance" + account.getBalance());

		} else {

			System.out.println("Please enter the correct pin");
		}

	}

}
