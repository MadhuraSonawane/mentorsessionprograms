package GeneralProgram;

public class UsernamePasword {
	void Details(int Id, String Password, String name) {
		System.out.println("Enter id :" + Id);
		System.out.println("Please enter emailId :" + Password);
		System.out.println("Please enter password :" + name);
	}

	public static void main(String[] args) {
		UsernamePasword test = new UsernamePasword();
		test.Details(3, "madhurasonawane@gmail.com", "madhu");

	}
}
