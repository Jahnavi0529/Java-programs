package DAY1;

import java.util.Scanner;

public class palindrome {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int n=p.nextInt();
		int num=n;
		int r=0;
		int rev=0;
		while(n!=0) {
			r=n%10;
			rev=rev*10+r;
			n=n/10;
		}
		if(num==rev) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not panlindrome");
		}

	}

}
