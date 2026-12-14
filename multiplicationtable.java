package DAY1;
import java.util.Scanner;
public class multiplicationtable {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int n=p.nextInt();
		for(int i=0;i<=10;i++) {
			System.out.println(n+"*"+i+"="+(n*i));
		}
		

	}

}
