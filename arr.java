package array;
import java.util.Scanner;
public class arr {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size:");
		int n=sc.nextInt();
		
		System.out.println("enter values:");
		int arr[]=new int[n];
		
		for(int i=0;i<n;i++)
		{
		//	System.out.println();
			arr[i]=sc.nextInt();
			
		}
		
	}

}
