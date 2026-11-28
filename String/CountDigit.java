
import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();       // User se number input lenge

        int count = 0;              // Digits count karne ke liye

        if (n == 0) {            
            count = 1;
        }

        else {
            n = Math.abs(n);        // Negative number ko positive banayenge

            while (n > 0) {       

                n = n / 10;         // Last digit remove karenge

                count++;      
        }

        System.out.println("Total Digits: " + count);

        sc.close();                 // Scanner close karenge
    }
}
}