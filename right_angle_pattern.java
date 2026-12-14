package DAY_1;
import java.util.Scanner;
public class right_angle_pattern {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int s=sc.nextInt();
        for(int i=s;i<=1;i++){
            for(int j=i;j<=s-1;j++){
                System.out.print("*");
            }
            System.out.println();

        }
       
	}

}
