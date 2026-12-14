package array;
import java.util.Scanner;

public class PalindromeArray2 {

    public static void main(String[] args) {

        Scanner p = new Scanner(System.in);

        System.out.print("Enter size: ");
        int size = p.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter elements:");
        for(int i = 0; i < size; i++) {
            arr[i] = p.nextInt();
        }

        for(int i = 0; i < size / 2; i++) {
            if(arr[i] != arr[size - 1 - i]) {
                System.out.println("Not a Palindrome");
                return;
            }
        }

        System.out.println("Palindrome");
        p.close();
    }
}