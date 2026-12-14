package array;
import java.util.*;
public class removeduplicate {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size:    ");
		int s=sc.nextInt();
		int arr[]= new int[s];
		int n=arr.length;
		
		System.out.println("Enter values:");
		for(int i=0;i<s;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<n;i++)
		{
			boolean isDuplicate=false;
			for(int j=0;j<i;j++)
			{
				if(arr[i]==arr[j])
				{
					isDuplicate=true;
					break;
				}
			}
			if(!isDuplicate)
			{
				System.out.print(arr[i]+" ");
			}
		}
	}

}
