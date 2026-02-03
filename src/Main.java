import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read two integers using nextInt()
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();

        // Print their sum using println
        System.out.println(num1 + num2);
      
        scanner.close();
    }
}
