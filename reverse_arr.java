package array;
import java.util.Scanner;
public class reverse_arr {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int size=p.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<size;i++) {
			System.out.println("enter values:");
			arr[i]=p.nextInt();
		}
		for(int i=arr.length-1;i>=0;i--) {
			System.out.println("Reverse array:"+arr[i]);
			
		}
		

	}

}
