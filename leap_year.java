package DAY_1;
import java.util.Scanner;
public class leap_year {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("Enter a year=");
		int n=p.nextInt();
		if (n%4==0 && n%100!=0 || n%400==0) {
			System.out.println("Leap year");
		}
		else {
			System.out.println("Not a leap year");
		}
	

	}

}
