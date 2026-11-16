
import java.util.Scanner;

public class Program2 {

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(3000);// Checked Exception
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

        System.out.println("Connection established");
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a : ");
        int a = scan.nextInt();
        System.out.println("Enter b : ");
        int b = scan.nextInt();
        int res = a / b; // compiler will not check UNCHECK EXCEPTIOPN
        System.out.println("Result : " + res);
        System.out.println("Connection terminated..");
    }
}
