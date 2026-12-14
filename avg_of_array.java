package array_2d;

import java.util.Scanner;

public class avg_of_array {

	public static void main(String[] args) {
		int arr[][]=new int[3][4];
		Scanner p=new Scanner(System.in);
		int r=arr.length;
		int c=arr[0].length;
		int m=r*c;
		float avg=0;
		int sum=0;
		System.out.println("give the values: ");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<c;j++) {
				arr[i][j]=p.nextInt();
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				sum=sum+arr[i][j];
				avg=(float)sum/m;
			}
		}
		System.out.println("sum: "+sum);
		System.out.println("avg: "+avg);

	}

}
