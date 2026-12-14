package DAY1;
import java.util.*;
public class missingnumarr {

	public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
//		System.out.println("enter size:");
//		int n=sc.nextInt();
//		System.out.println("Enter values:");
//		int arr[]=new int[n];
		
//		for(int i=0;i<n;i++)
//		{
//			arr[i]=sc.nextInt();
//		}
//		int sum=0;
//			if(arr[0]!=1)
//			{
//				System.out.println("missing number is 1");
//				return;
//			}
//			if(arr[1]!=2)
//			{
//				System.out.println("Missing num is 2");
//				return;
//			}
//			for(int i=0;i<n;i++)
//			{
//				sum=sum+arr[i];
//			}
//		
//		      sum=sum+1;
//             System.out.println(sum);
		
//		int arr[]= {1,2,3,5};
//		int v=1;
//		for(int i=0;i<arr.length;i++)
//		{
//			if(v<arr[i])
//			{
//				break;
//			}
//			else
//			{
//				v=v+arr[i];
//			}
//		}
//		System.out.println(v);
		
		int n=sc.nextInt();
		int count=0;
		while(n>0)
		{
			count=count+(n&1);
			n=n>>1;
		}
		System.out.println(count);
	}

}
