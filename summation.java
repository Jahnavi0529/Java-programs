package array;
import java.util.Scanner;
public class summation {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("Enter a number=");
		int n=p.nextInt();
		while(n>9) {
			int sum=0;
			while(n!=0) {
				sum=sum+n%10;
				n=n/10;
			}
			n=sum;
		System.out.println(n);
	    int x=sum;
	}
	}
	}
