package array_2d;
import java.util.Scanner;
public class sum_of_left_right_diagonal {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("enter Size:");
		int s=p.nextInt();
		int arr[][]=new int[3][3];
		int s1=0;
		int s2=0;
		int result=0;
		System.out.println("Enter values:");
		for(int i=0;i<s;i++) {
			for(int j=0;j<s;j++) {
				arr[i][j]=p.nextInt();
				if(i==j) {
					s1+=arr[i][j];
				}
				if(i+j==s-1) {
					s2+=arr[i][j];
				}
			}
		}
		result=s1-s2;
		System.out.println("Difference between left and right diagonal is="+result);
	}

}
