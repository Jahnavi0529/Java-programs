package DAY1;
import java.util.Scanner;
public class no_of_digits {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int n=p.nextInt();
		int count=0;
		while(n!=0) {
			count+=1;
			n=n/10;
		}
		System.out.println(count);

	}

}
