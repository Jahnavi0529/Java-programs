package DAY1;
import java.util.Scanner;
public class Jagged_Array {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		int a[][]=new int[10][];
		a[0]=new int[3];
		a[1]=new int[2];
		a[2]=new int[5];
		a[3]=new int[6];
		a[4]=new int[1];
		a[5]=new int[4];
		a[6]=new int[3];
		a[7]=new int[4];
		a[8]=new int[2];
		a[9]=new int[5];
		System.out.println("Enter the values:");
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				a[i][j]=p.nextInt();
			}
		}
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j]+" ");	
				}
			System.out.println();
			}
		
		
		}

}
