package array_2d;
import java.util.Scanner;
public class max_element_at_each_row {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int arr[][]=new int[3][3];
		System.out.println("Enter values:");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++){
					arr[i][j]=p.nextInt();
		}
	}
		for(int i=0;i<arr.length;i++) {
			int max=arr[i][0];
			for(int j=0;j<arr.length;j++){
				if(arr[i][j]>max) {
					max=arr[i][j];
				}
				}
			
		    System.out.println("Maximum Element="+max);
		}
	}
}