package DAY1;
import java.util.Scanner;
public class spynumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int s=0;
		int p=1;
		while(n!=0) {
			int r=n%10;
			s=s+r;
			p=p*r;
			n=n/10;
		}
		if(s==p) {
			System.out.print("Spy Number");
		}
		else {
			System.out.println("Not a Spy number");
		}

	}

}
