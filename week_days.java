package DAY_1;
import java.util.Scanner;
public class week_days {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("Enter day: ");
		String s=p.next();
		switch(s)
		{
		case "SUNDAY":
		{
			System.out.println(0);
			break;
		}
		case "MONDAY":
		{
			System.out.println(1);
		    break;
		}
		default:
		{
			System.out.println("Default day");
		}
		
		
	}

}
}