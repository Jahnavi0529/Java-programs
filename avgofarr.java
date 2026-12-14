package array;
import java.util.Scanner;
public class avgofarr {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int size=p.nextInt();
		int arr[]=new int[size];
		int l=arr.length;
		int sum=0;
		float avg=0;
		for(int i=0;i<size;i++) {
			System.out.println("Enter value:");
			arr[i]=p.nextInt();
			sum=sum+arr[i];
			avg=(float)sum/l;
		}
		System.out.println("the average of array is:"+avg);
	}

}
