package array_2d;
import java.util.Scanner;
public class sum_of_all_even_odd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int[3][3];
		int sum1=0;
		int sum2=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
		if(arr[i][j]%2==0) {
			sum1+=arr[i][j];
			System.out.println("Even sum="+sum1);
		}
		else {
			sum2+=arr[i][j];
			System.out.println("Odd sum="+sum2);
			
		}
		
			}}
	}

}
