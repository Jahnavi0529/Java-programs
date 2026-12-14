package DAY_1;
import java.util.Scanner;

public class vote {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("Enter age=");
		int a=p.nextInt();
		if (a>=19) {
			System.out.println("Eligible for vote");
		}
		else {
			System.out.println("Not eligible");
		}
	}

}
