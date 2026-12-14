package array_2d;
import java.util.Scanner;
public class transpose_array {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int arr[][]=new int[3][3];
		System.out.println("Enter values:");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				arr[i][j]=p.nextInt();
				System.out.print(arr[i][j]+" ");
			}
		}
		//System.out.println("=======");
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				int temp=arr[i][j];
				arr[i][j]=arr[j][i];
				arr[j][i]=temp;
				System.out.print(arr[j][i]+" ");	
				}
			}
		System.out.println();
		}
	}
