
import java.util.Scanner;
public class StringBasics{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in); // input lene ke liye
    String s = sc.next();// ek word ko input leta hai
    System.out.println(s); 
    String t = sc.nextLine();// puri line input leta hai
    System.out.println(t);
   sc.close();
}
}