package DAY1;
import java.util.Scanner;
public class switch_case {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("enter a=");
		char a=p.next().charAt(0);
		switch(a)
		{
		case 'a':
			System.out.println("ur in case1");
			break;
		case 'b':
			System.out.println("ur in case2");
			break;
		case 'c':
			System.out.println("ur in case3");
			break;
		case 'd':
			System.out.println("ur in case4");
			break;			
		case 'e':
			System.out.println("ur in case5");
			 break;
		
		default:
		{
			System.out.println("no case is statisfied");
		}
		}
	}

}
