package GeneralProgram;
public class MethodCalling {
	
	void Cashwithdraw() {
    System.out.println(" cash withdraw");
	}
	void CashDeposite() {
		System.out.println("cash deposite");
	}
	void checkBalance() {
		System.out.println(" balnce check");
	}
    void CustomerDeatils() {
		System.out.println("customer name");
		System.out.println("customer acc number");
		System.out.println("customer bank name");
		System.out.println("customer number");

	}
    public static void main(String[] args) {
		MethodCalling methods = new MethodCalling();
		methods.CashDeposite();
		methods.Cashwithdraw();
		methods.checkBalance();
		methods.CustomerDeatils();
	}
}
