package DAY1;
import java.util.Scanner;
public class reversenum {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int n=p.nextInt();
		int r=0;
		int rev=0;
		while(n!=0) {
			r=n%10;
			rev=rev*10+r;
			n=n/10;
		}
		System.out.println("reverse number="+rev);
		

	}

}
