package StarPattern;

public class HollowPattern_2 {

	public static void main(String[] args) {
		
		for (int line = 1; line <= 5; line++) {

			for (int space = 4; space >= line; space--) {

				System.out.print(" ");
			}

			//int num=1;
			
			for (int ast = 1; ast <= line; ast++) {

				if (line == 1 || line == 2 ||ast == 1 || line == ast || line == 5) {
					System.out.print("* ");
				}

				else {

					System.out.print("  ");
					//num++;
				}
              
			}
			System.out.println();

		}
	}

	}


