package StarPattern;

public class hollowrect_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for (int line = 1; line <=6 ; line++) {  //2<=4
			for (int ast = 1; ast <=6 ; ast++) { //1<=4 //2<=4 //3<=4 //4<=4
				if(line==1 || line==2 ||line==5 || line==6 || ast==1 || ast==2 || ast==5 || ast==6) { //F || F || F || F
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
				
			}
			System.out.println();

	}

	}}
