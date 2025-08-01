package Intw_TrickyQ;

public class trcky_1 {
	public static void main(String[] args) {

		int a = 20;
		int b = 20;
		int c = 30;

		int res = (a < b) ? (a < b ? a : c) : (b < c ? b : c);

		System.out.println(res);
	}
}
