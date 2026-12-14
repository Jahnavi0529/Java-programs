package DAY_1;
import java.util.Scanner;
public class grade_calculator {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("Enter the marks:");
		int n=p.nextInt();
		if (n>=90) {
			System.out.println("A+ grade");
			}
			else if (n>=80 && n<=89) {
				System.out.println("A grade");
			}
			else if (n>=70 && n<=79) {
				System.out.println("B grade");
			}
			else if(n>=69 && n<=60) {
				System.out.println("C grade");
			}
		
		else{
			System.out.println("Fail");
		}
		

	}}


