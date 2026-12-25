import java.util.Scanner;

public class HYPOTENUSE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a, b;
        System.out.println("Enter num1:");
        a = scanner.nextDouble();
        System.out.println("Enter num1=2:");
        b = scanner.nextDouble();
        double result;
        result = Math.sqrt(Math.pow(a, 2) * Math.pow(b, 2));
        System.out.println(result);

        scanner.close();
    }
}
