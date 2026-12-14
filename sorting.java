package array;
import java.util.Scanner;
public class sorting {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("enter size");
		int s=p.nextInt();
		int arr[]=new int[s];
		System.out.println("Enter values:");
		for(int i=0;i<s;i++) {
			arr[i]=p.nextInt();
		}
		for(int i=0;i<s;i++) {
		for(int j=0;j<s-1-i;j++) {
		    if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}}
		for(int i=0;i<s;i++) {
				System.out.println(arr[i]);
				
			}
		}
	}


