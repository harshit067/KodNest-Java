
import java.util.Scanner;

public class Program1 {

    public static void main(String[] args) {
        System.out.println("Connection Established");
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter value of a: ");
            int a = scanner.nextInt();
            System.out.println("Enter value of b: ");
            int b = scanner.nextInt();
            int res = a / b;
            System.out.println(res);
        } catch (Exception e) {
            System.out.println("Exception Handled");
        }
    }
}
