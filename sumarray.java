package array;
import java.util.Scanner;
public class sumarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		int sum=0;
		for(int i=0;i<size;i++) {
			System.out.println("Enter the valus of array:"+i);
			arr[i]=sc.nextInt();
			sum=sum+arr[i];
		}
		System.out.println("sum of numbers in a given array is:" +sum);

	}

}
