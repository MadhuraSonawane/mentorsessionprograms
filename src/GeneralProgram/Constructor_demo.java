package GeneralProgram;

public class Constructor_demo {


	private Constructor_demo(int x, int z) {

		int res = x + z;

		System.out.println(res);

		System.out.println("args");

	}

	public static void main(String[] args) {

		Constructor_demo n = new Constructor_demo(23, 11);

	}

}
