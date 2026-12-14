package array_2d;
import java.util.Scanner;
public class sum_of_array {
	public static void main(String[] args) {
		int arr[][]=new int[3][4];
		Scanner sc=new Scanner(System.in);
		int sum=0;
		System.out.println("give the values: ");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				sum=sum+arr[i][j];
			}
		}
		System.out.println("sum: "+sum);
	}
}
