package array;
import java.util.Scanner;

public class TwoArraysEqualOrNot {

    public static void main(String[] args) {

        Scanner p = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int s1 = p.nextInt();
        int a1[] = new int[s1];

        System.out.println("Enter elements of first array:");
        for(int i = 0; i < s1; i++) {
            a1[i] = p.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int s2 = p.nextInt();
        int a2[] = new int[s2];

        System.out.println("Enter elements of second array:");
        for(int i = 0; i < s2; i++) {
            a2[i] = p.nextInt();
        }
        if(s1 != s2) {
            System.out.println("Arrays are Not Equal");
            return;
        }
        for(int i = 0; i < s1; i++) {
            if(a1[i] != a2[i]) {
                System.out.println("Arrays are Not Equal");
                return;
            }
        }
        System.out.println("Arrays are Equal");
    }
}