package DAY1;
import java.util.Scanner;
public class armstrongnum {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int n=p.nextInt();
		int m=n;
		int count=0;
		while(m!=0) {
			count=count+1;
			m=m/10;
		}
		m=n;
		int sum=0;
		while(m!=0) {
			int r= m%10;
			int x=1;
			for(int i=0;i<count;i++) {
				x=x*r;
			}
			sum=sum+x;
			m=m/10;
		}
		if(n==sum) {
			System.out.println("armstrong");
	}
		else {
			System.out.println("Not armstrong");
		}
	}
}
