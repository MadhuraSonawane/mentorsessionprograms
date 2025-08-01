package oopsConcept.cim;

public class ATM {

	private String accNaccountNumber;

	private double balance;

	private int pin;

	public String getAccNaccountNumber() {
		return accNaccountNumber;
	}

	public void setAccNaccountNumber(String accNaccountNumber) {
		this.accNaccountNumber = accNaccountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {

		if (balance >= 0) {
			this.balance = balance;
		} else {
			System.out.println("invalid balance");
			this.balance = 0;

		}
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public boolean authentiPin(int entrpin) {

		return this.pin == entrpin;

	}

	public void deposite(double amount) {

		if (amount > 0) {
			this.balance = balance + amount;

			System.out.println("deposite amount =" + amount);
			System.out.println("actual balance is " + balance);

		} else {

			System.out.println("invalid desposite amount");
		}
	}

	public void withdraw(double amount) {

		if (amount > 0 && amount < balance) {
			this.balance = balance - amount;

			System.out.println("withdraw amount =" + amount);
			System.out.println("actual balance is " + balance);
		} else {

			System.out.println("insufficient balance");
		}

	}

}