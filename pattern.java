package DAY1;
import java.util.Scanner;
public class pattern {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int size=p.nextInt();
		for(int row=0;row<=size;row++) {
			for(int col=0;col<=size;col++) {
				if(row==0||row==size||col==0||col==size||row==col||row+col==size-1||col==size/2||row==size/2) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
				
				
	
		}
		
	

	}

}
