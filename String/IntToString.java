
import java.util.Scanner;

public class IntToString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        String s = "";  // Empty string

        s += n;

        String str = Integer.toString(n);

        System.out.println("Using += : " + s);

        System.out.println("Using toString(): " + str);

        sc.close();
    }
}
