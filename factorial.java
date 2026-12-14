package DAY1;
import java.util.Scanner;
public class factorial {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter:");
		int n=sc.nextInt();
		int p=1;
		int sum=0;
		while(n!=0) {
			int r=n%10;
			for(int i=1;i<=r;i++) {
			p=p*i;
			sum=sum+p;
			n=n/10;}
			System.out.println(sum);
	}
		

	}
}
