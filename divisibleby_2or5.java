package DAY1;
import java.util.Scanner;

public class divisibleby_2or5 {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("enter a num=");
		int a=p.nextInt();
		if (a%5==0) {
			if (a%2==0) {
				System.out.println("Dvisible by 2 and 5");
			}
			else {
				System.out.println("Divisible by 2");
			}
		}
		else {
			System.out.println("Not possible");
		}
		
	}

}
