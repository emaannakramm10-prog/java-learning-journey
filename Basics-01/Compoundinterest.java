
import java.util.Scanner;
public class Compoundinterest {
    public static void  main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int option;
        double   principal,interest_rate,total,semi,years,power,times,interest;
System.out.println("------------------------------------------------------------");
System.out.println("\t\tCompound Interest Calculator ");
System.out.println("------------------------------------------------------------");
System.out.println("Enter the amount borrowed/invested: ");
        principal = scanner.nextDouble();
System.out.println("Enter interest rate: ");
interest_rate = scanner.nextDouble();
System.out.println("Interst will go on for how many years?: ");
years = scanner.nextDouble();
System.out.println("INterest will compound\n1.Monthly\n2.Quaterly\n3.Yearly");
option = scanner.nextInt();
switch (option) {
    case 1:
        power=(double)12*years;
        times=12.0;
        break;
}
    }
}